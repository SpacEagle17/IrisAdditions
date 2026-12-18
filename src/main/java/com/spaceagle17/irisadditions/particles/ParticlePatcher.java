package com.spaceagle17.irisadditions.particles;

import io.github.douira.glsl_transformer.ast.node.Identifier;
import io.github.douira.glsl_transformer.ast.node.TranslationUnit;
import io.github.douira.glsl_transformer.ast.node.declaration.TypeAndInitDeclaration;
import io.github.douira.glsl_transformer.ast.node.external_declaration.DeclarationExternalDeclaration;
import io.github.douira.glsl_transformer.ast.node.type.specifier.BuiltinNumericTypeSpecifier;
import io.github.douira.glsl_transformer.ast.query.Root;
import io.github.douira.glsl_transformer.ast.transform.ASTInjectionPoint;
import io.github.douira.glsl_transformer.ast.transform.ASTParser;
import io.github.douira.glsl_transformer.util.Type;

// Adapted from Iris by SpacEagle17 (LGPL-3.0), changed for IrisAdditions in 2026. See 3rd_party_licenses/Iris-LGPL-3.0.txt
// https://github.com/IrisShaders/Iris/pull/3487
public final class ParticlePatcher {
    private static final String NAME = "mc_Entity";
    private static final String ALIAS = "iris_ParticleId";
    // Unsigned attributes store the ID plus one so that a missing ID is zero, undo that here.
    private static final String SOURCE = "ivec2(" + ParticleFormat.ATTRIBUTE + ") - 1";

    private ParticlePatcher() {}

    // Packs declare mc_Entity as a float, but particles bind it as an integer attribute, so it reads back as zero. Swap the
    // pack's declaration for the integer type and hand it a converted alias.
    public static void patch(ASTParser t, TranslationUnit tree, Root root) {
        Type dimension = Type.BOOL;
        for (Identifier id : root.identifierIndex.get(NAME)) {
            TypeAndInitDeclaration initDeclaration = (TypeAndInitDeclaration) id.getAncestor(2, 0,
                    TypeAndInitDeclaration.class::isInstance);
            if (initDeclaration == null) {
                continue;
            }
            DeclarationExternalDeclaration declaration = (DeclarationExternalDeclaration) initDeclaration.getAncestor(1, 0,
                    DeclarationExternalDeclaration.class::isInstance);
            if (declaration == null) {
                continue;
            }
            if (initDeclaration.getType().getTypeSpecifier() instanceof BuiltinNumericTypeSpecifier numeric) {
                dimension = numeric.type;

                declaration.detachAndDelete();
                initDeclaration.detachAndDelete();
                id.detachAndDelete();
                break;
            }
        }

        if (dimension == Type.BOOL) {
            return;
        }

        root.replaceReferenceExpressions(t, NAME, ALIAS);

        String type = dimension.getCompactName();
        if (!type.matches("float|int|i?vec[234]")) {
            throw new IllegalStateException("Got an invalid format for " + NAME + " (" + type + ").");
        }
        char last = type.charAt(type.length() - 1);
        String components = "xyzw".substring(0, Character.isDigit(last) ? last - '0' : 1);
        tree.parseAndInjectNode(t, ASTInjectionPoint.BEFORE_DECLARATIONS,
                type + " " + ALIAS + " = " + type + "(ivec4(" + SOURCE + ", 0, 1)." + components + ");");
        tree.parseAndInjectNode(t, ASTInjectionPoint.BEFORE_DECLARATIONS, "in uvec2 " + ParticleFormat.ATTRIBUTE + ";");
    }
}
