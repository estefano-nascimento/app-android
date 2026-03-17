package br.com.xpinc.global.customeradditionalquestions.features.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000b\u001a\u00020\n2\"\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\tH\u0016¢\u0006\u0004\b\u000b\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/AnswersCacheImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/AnswersCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/IsEnabledMessage;", "", "IsEnabledMessage", "(Ljava/util/HashMap;)V", "()Ljava/util/HashMap;", "IsEnabledMessageCompanion", "()V", "FlutterError", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnswersCacheImpl implements AnswersCache {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ICache IsEnabledMessage;

    @Inject
    public AnswersCacheImpl(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.IsEnabledMessage = iCache;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.data.AnswersCache
    public final void IsEnabledMessage(HashMap<String, Object> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.ColorUtils("BUNDLE_ADDITIONAL_ANSWERS", p0);
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.data.AnswersCache
    public final HashMap<String, Object> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        HashMap<String, Object> map = (HashMap) this.IsEnabledMessage.ColorUtils("BUNDLE_ADDITIONAL_ANSWERS");
        if (map != null) {
            return map;
        }
        HashMap<String, Object> map2 = new HashMap<>();
        int i3 = IsEnabledMessageCompanion + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return map2;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.data.AnswersCache
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.IsEnabledMessageCompanion("BUNDLE_ADDITIONAL_ANSWERS");
        int i4 = ColorUtils + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/AnswersCacheImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 31;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
