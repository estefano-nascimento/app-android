package br.com.xpinc.termspolicy.core.data.model;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\b\u0004\b`\u0018\u0000 \u0007*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0007R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/model/TermsPolicyBaseData;", "T", "", "", "getData", "()Ljava/util/List;", "data", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TermsPolicyBaseData<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String EMPTY_DATA = "{\"data\": [] }";

    List<T> getData();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/model/TermsPolicyBaseData$Companion;", "", "<init>", "()V", "", "EMPTY_DATA", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String EMPTY_DATA = "{\"data\": [] }";
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        static {
            int i = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 11 / 0;
            }
        }
    }
}
