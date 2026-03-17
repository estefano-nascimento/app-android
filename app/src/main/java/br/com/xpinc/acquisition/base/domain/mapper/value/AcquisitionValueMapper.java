package br.com.xpinc.acquisition.base.domain.mapper.value;

import br.com.xpinc.acquisition.base.domain.model.AcquisitionValueType;
import br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002$\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ#\u0010\n\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/value/AcquisitionValueMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lkotlin/Pair;", "", "Lkotlin/jvm/JvmSuppressWildcards;", "Lbr/com/xpinc/acquisition/commons/formatter/CommonsNumberFormatter;", "p0", "p1", "<init>", "(Lbr/com/xpinc/acquisition/commons/formatter/CommonsNumberFormatter;Lbr/com/xpinc/acquisition/commons/formatter/CommonsNumberFormatter;)V", "ColorUtilsCompanion", "(Lkotlin/Pair;)Ljava/lang/String;", "Lbr/com/xpinc/acquisition/base/domain/model/AcquisitionValueType;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/domain/model/AcquisitionValueType;", "Lbr/com/xpinc/acquisition/commons/formatter/CommonsNumberFormatter;", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionValueMapper implements IMapper<Pair<String, String>, String> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CommonsNumberFormatter ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CommonsNumberFormatter IsEnabledMessage;

    @Inject
    public AcquisitionValueMapper(CommonsNumberFormatter commonsNumberFormatter, CommonsNumberFormatter commonsNumberFormatter2) {
        Intrinsics.checkNotNullParameter(commonsNumberFormatter, "");
        Intrinsics.checkNotNullParameter(commonsNumberFormatter2, "");
        this.IsEnabledMessage = commonsNumberFormatter;
        this.ColorUtils = commonsNumberFormatter2;
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ String map(Pair<String, String> pair) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        Pair<String, String> pair2 = pair;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(pair2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strColorUtilsCompanion = ColorUtilsCompanion(pair2);
        int i3 = ColorUtilsCompanion + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtilsCompanion;
    }

    public final String ColorUtilsCompanion(Pair<String, String> p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strComponent1 = p0.component1();
        String strComponent2 = p0.component2();
        int i4 = WhenMappings.$EnumSwitchMapping$0[IsEnabledMessageCompanion(strComponent1).ordinal()];
        if (i4 == 1) {
            String strColorUtils = CommonsNumberFormatter.ColorUtils(this.IsEnabledMessage, strComponent2);
            int i5 = FlutterError + 47;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return strColorUtils;
        }
        if (i4 == 2) {
            return CommonsNumberFormatter.ColorUtils(this.ColorUtils, strComponent2);
        }
        if (i4 != 3) {
            return strComponent2;
        }
        int i7 = FlutterError + 17;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return this.IsEnabledMessage.IsEnabledMessage(strComponent2, true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
    
        if (r4 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        return br.com.xpinc.acquisition.base.domain.model.AcquisitionValueType.UNKNOWN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.acquisition.base.domain.model.AcquisitionValueType IsEnabledMessageCompanion(java.lang.String r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.acquisition.base.domain.model.AcquisitionValueType[] r1 = br.com.xpinc.acquisition.base.domain.model.AcquisitionValueType.values()
            int r2 = r1.length
            int r3 = br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper.FlutterError
            int r3 = r3 + 1
            int r4 = r3 % 128
            br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            r3 = 0
        L12:
            r4 = 0
            if (r3 >= r2) goto L3e
            int r5 = br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper.ColorUtilsCompanion
            int r5 = r5 + 39
            int r6 = r5 % 128
            br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper.FlutterError = r6
            int r5 = r5 % r0
            r5 = r1[r3]
            java.lang.String r6 = r5.getType()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L3b
            int r7 = br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper.ColorUtilsCompanion
            int r7 = r7 + 63
            int r1 = r7 % 128
            br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper.FlutterError = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L37
            r4 = r5
            goto L3e
        L37:
            r4.hashCode()
            throw r4
        L3b:
            int r3 = r3 + 1
            goto L12
        L3e:
            if (r4 != 0) goto L42
            br.com.xpinc.acquisition.base.domain.model.AcquisitionValueType r4 = br.com.xpinc.acquisition.base.domain.model.AcquisitionValueType.UNKNOWN
        L42:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper.IsEnabledMessageCompanion(java.lang.String):br.com.xpinc.acquisition.base.domain.model.AcquisitionValueType");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[AcquisitionValueType.values().length];
            try {
                iArr[AcquisitionValueType.CURRENCY.ordinal()] = 1;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionValueType.PERCENTAGE.ordinal()] = 2;
                int i2 = FlutterError + 83;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AcquisitionValueType.NUMBER.ordinal()] = 3;
                int i4 = FlutterError + 63;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
