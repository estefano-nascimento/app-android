package com.tencent.could.huiyansdk.utils;

import com.tencent.could.huiyansdk.enums.HuiYanAuthEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class m extends ArrayList<HuiYanAuthEvent> {
    public m(n nVar) {
        add(HuiYanAuthEvent.OPEN_MOUTH_CHECK_DONE);
        add(HuiYanAuthEvent.SILENCE_CHECK_DONE);
        add(HuiYanAuthEvent.BLINK_CHECK_DONE);
        add(HuiYanAuthEvent.NOD_HEAD_CHECK_DONE);
        add(HuiYanAuthEvent.SHAKE_HEAD_CHECK_DONE);
    }
}
