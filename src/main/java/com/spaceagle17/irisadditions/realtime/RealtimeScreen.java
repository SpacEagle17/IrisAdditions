package com.spaceagle17.irisadditions.realtime;

import net.irisshaders.iris.gui.element.widget.AbstractElementWidget;

public interface RealtimeScreen {
    void irisAdditions$setDraggedButton(AbstractElementWidget<?> widget);

    // The iris buttons only hear about mouse stuff directly above them, this tells them about any release
    void irisAdditions$runOnNextMouseRelease(Runnable action);
}
