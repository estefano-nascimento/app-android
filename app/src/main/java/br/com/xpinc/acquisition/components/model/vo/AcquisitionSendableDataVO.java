package br.com.xpinc.acquisition.components.model.vo;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0014\u0010\u0005\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionSendableDataVO;", "", "", "getSendableData", "()Ljava/lang/String;", "sendableData", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AcquisitionSendableDataVO {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    String getSendableData();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionSendableDataVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionSendableDataVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionSendableDataVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionSendableDataVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage = 1;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final AcquisitionSendableDataVO DEFAULT = new AcquisitionSendableDataVO() { // from class: br.com.xpinc.acquisition.components.model.vo.AcquisitionSendableDataVO$Companion$DEFAULT$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;
            private final String sendableData = "";

            @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionSendableDataVO
            public final String getSendableData() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return this.sendableData;
                }
                throw null;
            }
        };

        private Companion() {
        }

        static {
            int i = ColorUtils + 115;
            FlutterError = i % 128;
            int i2 = i % 2;
        }

        public final AcquisitionSendableDataVO getDEFAULT() {
            AcquisitionSendableDataVO acquisitionSendableDataVO;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 3;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                acquisitionSendableDataVO = DEFAULT;
                int i4 = 21 / 0;
            } else {
                acquisitionSendableDataVO = DEFAULT;
            }
            int i5 = i2 + 115;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return acquisitionSendableDataVO;
        }
    }
}
