package com.tencent.could.huiyansdk.fragments;

import com.tencent.could.huiyansdk.manager.e;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class h implements YtSDKKitFramework.IYTBaseFunctionListener {
    public final /* synthetic */ AuthingFragment a;

    public h(AuthingFragment authingFragment) {
        this.a = authingFragment;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTBaseFunctionListener
    public String base64Encode(byte[] bArr, int i) {
        return null;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTBaseFunctionListener
    public void detectActionDone(int i) {
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTBaseFunctionListener
    public HashMap<String, Integer> getFrameResult(Object obj) {
        return null;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYTBaseFunctionListener
    public byte[] getVoiceData() {
        try {
            InputStream inputStreamOpen = this.a.getContextResources().getAssets().open("readnum6098.spx");
            bArr = inputStreamOpen.available() != 0 ? new byte[inputStreamOpen.available()] : null;
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
        } catch (Exception e) {
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("get voice failed ");
            sb.append(e.getLocalizedMessage());
            eVar.a(2, "AuthingFragment", sb.toString());
        }
        return bArr;
    }
}
