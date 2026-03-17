package com.tencent.youtu.sdkkitframework.liveness;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.liveness.ActionLivenessState;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class c extends HashMap<String, Object> {
    public final /* synthetic */ String a;

    public c(ActionLivenessState.j jVar, String str) {
        this.a = str;
        put(StateEvent.Name.CONSERVATION_VIDEO_MESSAGE, str);
    }
}
