package com.tencent.cloud.ai.network.okhttp3;

/* JADX INFO: loaded from: classes10.dex */
public abstract class m {
    public static final m IsEnabledMessage = new a();

    public class a extends m {
    }

    public interface b {
        m ColorUtils();
    }

    public static /* synthetic */ m FlutterError(m mVar) {
        return mVar;
    }

    public static b IsEnabledMessageCompanion(final m mVar) {
        return new b() { // from class: com.tencent.cloud.ai.network.okhttp3.m$$ExternalSyntheticLambda0
            @Override // com.tencent.cloud.ai.network.okhttp3.m.b
            public final m ColorUtils() {
                return m.FlutterError(this.ColorUtilsCompanion);
            }
        };
    }
}
