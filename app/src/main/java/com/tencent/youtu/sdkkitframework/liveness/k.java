package com.tencent.youtu.sdkkitframework.liveness;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class k extends HashMap<String, Object> {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public k(NetLivenessReqResultState netLivenessReqResultState, String str, String str2) {
        this.a = str;
        this.b = str2;
        put(StateEvent.Name.UI_ACTION, StateEvent.ActionValue.LIVE_DATA_CB);
        put(StateEvent.Name.SELECT_DATA_S, str);
        put(StateEvent.Name.ACTION_DATA_S, str2);
    }
}
