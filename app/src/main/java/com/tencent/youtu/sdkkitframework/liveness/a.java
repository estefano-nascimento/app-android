package com.tencent.youtu.sdkkitframework.liveness;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.liveness.ActionLivenessState;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class a extends HashMap<String, Object> {
    public final /* synthetic */ ActionLivenessState.j a;

    public a(ActionLivenessState.j jVar) {
        this.a = jVar;
        put(StateEvent.Name.ACTION_DETECT_DONE_TYPE, Integer.valueOf(ActionLivenessState.this.g));
        put(StateEvent.Name.ACTION_DETECT_DONE_LAST_COUNT, Integer.valueOf(ActionLivenessState.this.h == null ? 0 : ActionLivenessState.this.h.length - (ActionLivenessState.this.i + 1)));
    }
}
