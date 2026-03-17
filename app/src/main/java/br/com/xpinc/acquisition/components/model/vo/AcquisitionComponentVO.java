package br.com.xpinc.acquisition.components.model.vo;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0014\u0010\u0005\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "", "", "getUniqueId", "()Ljava/lang/String;", "uniqueId", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AcquisitionComponentVO {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    String getUniqueId();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private static int IsEnabledMessageCompanion;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final AcquisitionComponentVO DEFAULT = new AcquisitionComponentVO() { // from class: br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO$Companion$DEFAULT$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
            public final String getUniqueId() {
                int i = 2 % 2;
                int i2 = ColorUtils + 105;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return "";
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };

        private Companion() {
        }

        static {
            int i = ColorUtils + 7;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 63 / 0;
            }
        }

        public final AcquisitionComponentVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 11;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            AcquisitionComponentVO acquisitionComponentVO = DEFAULT;
            int i5 = i3 + 107;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return acquisitionComponentVO;
        }
    }
}
