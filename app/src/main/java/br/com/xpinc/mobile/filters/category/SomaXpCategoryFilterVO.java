package br.com.xpinc.mobile.filters.category;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\u0001EB]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u0019J\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010!J\u0012\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b)\u0010\u0019J\u0010\u0010*\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b*\u0010\u0019J\u0010\u0010+\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b+\u0010\u0019Jj\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0007¢\u0006\u0004\b.\u0010\u0017J\u0010\u0010/\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b/\u0010!J\u001d\u00103\u001a\u00020\u001b2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u0007¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b8\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b9\u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010&R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010(\"\u0004\b>\u0010?R\"\u0010\r\u001a\u00020\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010@\u001a\u0004\b\r\u0010\u0019\"\u0004\bA\u0010BR\"\u0010\u000e\u001a\u00020\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010@\u001a\u0004\bC\u0010\u0019\"\u0004\bD\u0010BR\u001a\u0010\u000f\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010@\u001a\u0004\b\u000f\u0010\u0019"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "Landroid/os/Parcelable;", "", "id", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO$Type;", "type", "label", "", "labelRes", "", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterItemVO;", FirebaseAnalytics.Param.ITEMS, "", "isQuickFilter", "shouldShowClearButton", "isOrdinationType", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO$Type;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;ZZZ)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "hasSelectedFilter", "()Z", "hasMoreThanOneSelectedFilter", "", "removeSelected", "()V", "isBadgeEnabled", "shouldShowBadge", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO$Type;", "component3", "component4", "()Ljava/lang/Integer;", "component5", "()Ljava/util/List;", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO$Type;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;ZZZ)Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "describeContents", "toString", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getId", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO$Type;", "getType", "getLabel", "Ljava/lang/Integer;", "getLabelRes", "Ljava/util/List;", "getItems", "setItems", "(Ljava/util/List;)V", "Z", "setQuickFilter", "(Z)V", "getShouldShowClearButton", "setShouldShowClearButton", "Type"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpCategoryFilterVO implements Parcelable {
    public static final Parcelable.Creator<SomaXpCategoryFilterVO> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String id;
    private final boolean isOrdinationType;
    private boolean isQuickFilter;
    private List<SomaXpCategoryFilterItemVO> items;
    private final String label;
    private final Integer labelRes;
    private boolean shouldShowClearButton;
    private final Type type;

    public SomaXpCategoryFilterVO(String str, Type type, String str2, Integer num, List<SomaXpCategoryFilterItemVO> list, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.id = str;
        this.type = type;
        this.label = str2;
        this.labelRes = num;
        this.items = list;
        this.isQuickFilter = z;
        this.shouldShowClearButton = z2;
        this.isOrdinationType = z3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCategoryFilterVO(String str, Type type, String str2, Integer num, List list, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num2;
        List listEmptyList;
        boolean z4;
        boolean z5;
        boolean z6;
        String str3 = (i & 4) != 0 ? null : str2;
        if ((i & 8) != 0) {
            int i2 = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i3 = 2 % 2;
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i & 16) != 0) {
            int i4 = IsEnabledMessageCompanion + 109;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = list;
        }
        if ((i & 32) != 0) {
            int i6 = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            z4 = true;
        } else {
            z4 = z;
        }
        if ((i & 64) != 0) {
            int i9 = ColorUtilsCompanion + 121;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            z5 = false;
        } else {
            z5 = z2;
        }
        if ((i & 128) != 0) {
            int i11 = 2 % 2;
            z6 = false;
        } else {
            z6 = z3;
        }
        this(str, type, str3, num2, listEmptyList, z4, z5, z6);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO$Type;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "ColorUtils", "IsEnabledMessage", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Type {
        private static int Messages_gKt = 0;
        private static final /* synthetic */ EnumEntries ToggleMessage;
        private static int ToggleMessageCompanion = 0;
        private static int WakelockPlusApi = 1;
        private static final /* synthetic */ Type[] WakelockPlusApiCompanion;
        private static int WakelockPlusApiCompanioncodec2 = 1;
        public static final Type IsEnabledMessageCompanion = new Type("SINGLE_SELECTION", 0);
        public static final Type ColorUtils = new Type("MULTI_SELECTION", 1);
        public static final Type IsEnabledMessage = new Type("RANGE", 2);
        public static final Type ColorUtilsCompanion = new Type("MULTI_SELECTION_TAG", 3);
        public static final Type FlutterError = new Type("PERIOD_SELECTION", 4);

        private Type(String str, int i) {
        }

        static {
            Type[] typeArrColorUtilsCompanion = ColorUtilsCompanion();
            WakelockPlusApiCompanion = typeArrColorUtilsCompanion;
            ToggleMessage = EnumEntriesKt.enumEntries(typeArrColorUtilsCompanion);
            int i = WakelockPlusApiCompanioncodec2 + 13;
            ToggleMessageCompanion = i % 128;
            int i2 = i % 2;
        }

        public static Type valueOf(String str) {
            int i = 2 % 2;
            int i2 = WakelockPlusApi + 85;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Type type = (Type) Enum.valueOf(Type.class, str);
            int i4 = WakelockPlusApi + 105;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return type;
        }

        public static Type[] values() {
            int i = 2 % 2;
            int i2 = WakelockPlusApi + 61;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Type[] typeArr = (Type[]) WakelockPlusApiCompanion.clone();
            int i4 = WakelockPlusApi + 7;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                return typeArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ Type[] ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = Messages_gKt;
            int i3 = i2 + 71;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            Type[] typeArr = {IsEnabledMessageCompanion, ColorUtils, IsEnabledMessage, ColorUtilsCompanion, FlutterError};
            int i5 = i2 + 73;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 58 / 0;
            }
            return typeArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d A[PHI: r2
      0x001d: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v7 java.lang.String) binds: [B:8:0x001b, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.ColorUtilsCompanion
            int r2 = r1 + 85
            int r3 = r2 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            r5 = 0
            if (r2 != 0) goto L19
            java.lang.String r2 = r8.label
            r6 = 95
            int r6 = r6 / r4
            if (r2 == 0) goto L46
            goto L1d
        L19:
            java.lang.String r2 = r8.label
            if (r2 == 0) goto L46
        L1d:
            int r1 = r1 + 117
            int r6 = r1 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.IsEnabledMessageCompanion = r6
            int r1 = r1 % r0
            if (r1 == 0) goto L43
            boolean r1 = r9 instanceof br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO
            if (r1 == r3) goto L2c
            r1 = r5
            goto L2f
        L2c:
            r1 = r9
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r1 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO) r1
        L2f:
            if (r1 == 0) goto L3b
            int r6 = r6 + 71
            int r7 = r6 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.ColorUtilsCompanion = r7
            int r6 = r6 % r0
            java.lang.String r1 = r1.label
            goto L3c
        L3b:
            r1 = r5
        L3c:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 != 0) goto L7f
            goto L46
        L43:
            boolean r9 = r9 instanceof br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO
            throw r5
        L46:
            java.lang.Integer r1 = r8.labelRes
            if (r1 == 0) goto L7e
            int r2 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.IsEnabledMessageCompanion
            int r6 = r2 + 25
            int r7 = r6 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.ColorUtilsCompanion = r7
            int r6 = r6 % r0
            if (r6 == 0) goto L5e
            boolean r6 = r9 instanceof br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO
            r7 = 48
            int r7 = r7 / r4
            r6 = r6 ^ r3
            if (r6 == 0) goto L62
            goto L65
        L5e:
            boolean r6 = r9 instanceof br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO
            if (r6 == 0) goto L65
        L62:
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO r9 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO) r9
            goto L66
        L65:
            r9 = r5
        L66:
            if (r9 == 0) goto L77
            int r2 = r2 + 125
            int r6 = r2 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.ColorUtilsCompanion = r6
            int r2 = r2 % r0
            if (r2 != 0) goto L74
            java.lang.Integer r5 = r9.labelRes
            goto L77
        L74:
            java.lang.Integer r9 = r9.labelRes
            throw r5
        L77:
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r9 == 0) goto L7e
            goto L7f
        L7e:
            r3 = r4
        L7f:
            int r9 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.IsEnabledMessageCompanion
            int r9 = r9 + 49
            int r1 = r9 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.ColorUtilsCompanion = r1
            int r9 = r9 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.label;
        if (str != null) {
            int i2 = ColorUtilsCompanion + 17;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = str.hashCode();
            if (i3 == 0) {
                int i4 = 6 / 0;
            }
        } else {
            iHashCode = 0;
        }
        Integer num = this.labelRes;
        int iHashCode2 = iHashCode + (num != null ? num.hashCode() : 0);
        int i5 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return iHashCode2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026 A[PHI: r1
      0x0026: PHI (r1v6 java.util.List<br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO>) = 
      (r1v5 java.util.List<br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO>)
      (r1v13 java.util.List<br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO>)
     binds: [B:8:0x0023, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean hasSelectedFilter() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.ColorUtilsCompanion
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L1c
            java.util.List<br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO> r1 = r6.items
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r4 = r1 instanceof java.util.Collection
            r5 = 15
            int r5 = r5 / r2
            if (r4 == 0) goto L31
            goto L26
        L1c:
            java.util.List<br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO> r1 = r6.items
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r4 = r1 instanceof java.util.Collection
            r4 = r4 ^ r3
            if (r4 == 0) goto L26
            goto L31
        L26:
            r4 = r1
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ r3
            if (r4 == r3) goto L31
            goto L51
        L31:
            java.util.Iterator r1 = r1.iterator()
        L35:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L51
            java.lang.Object r4 = r1.next()
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO r4 = (br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterItemVO) r4
            boolean r4 = r4.isSelected()
            if (r4 == 0) goto L35
            int r1 = br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.ColorUtilsCompanion
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = r3
        L51:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO.hasSelectedFilter():boolean");
    }

    public final void removeSelected() {
        Iterator it;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            it = this.items.iterator();
            int i3 = 92 / 0;
        } else {
            it = this.items.iterator();
        }
        while (!(!it.hasNext())) {
            int i4 = ColorUtilsCompanion + 123;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            SomaXpCategoryFilterItemVO somaXpCategoryFilterItemVO = (SomaXpCategoryFilterItemVO) it.next();
            somaXpCategoryFilterItemVO.setSelected(false);
            somaXpCategoryFilterItemVO.setMinSelected(somaXpCategoryFilterItemVO.getMin());
            somaXpCategoryFilterItemVO.setMaxSelected(somaXpCategoryFilterItemVO.getMax());
        }
    }

    public final boolean isBadgeEnabled() {
        boolean z;
        int i = 2 % 2;
        if (this.type == Type.ColorUtils || this.type == Type.ColorUtilsCompanion) {
            int i2 = ColorUtilsCompanion + 73;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            z = false;
        }
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean shouldShowBadge() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            isBadgeEnabled();
            throw null;
        }
        boolean z = false;
        if (isBadgeEnabled() && !(!hasMoreThanOneSelectedFilter())) {
            int i3 = IsEnabledMessageCompanion + 9;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                z = true;
            }
        }
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean hasMoreThanOneSelectedFilter() {
        int i = 2 % 2;
        List<SomaXpCategoryFilterItemVO> list = this.items;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                int i3 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                if (((SomaXpCategoryFilterItemVO) it.next()).isSelected() && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            if (i2 > 1) {
                int i5 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                z = true;
            }
        }
        int i7 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int iIntValue;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.id);
        dest.writeString(this.type.name());
        dest.writeString(this.label);
        Integer num = this.labelRes;
        if (num == null) {
            int i2 = IsEnabledMessageCompanion + 67;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        List<SomaXpCategoryFilterItemVO> list = this.items;
        dest.writeInt(list.size());
        Iterator<SomaXpCategoryFilterItemVO> it = list.iterator();
        int i4 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.isQuickFilter ? 1 : 0);
        dest.writeInt(this.shouldShowClearButton ? 1 : 0);
        dest.writeInt(this.isOrdinationType ? 1 : 0);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        Type type = this.type;
        String str2 = this.label;
        Integer num = this.labelRes;
        List<SomaXpCategoryFilterItemVO> list = this.items;
        boolean z = this.isQuickFilter;
        boolean z2 = this.shouldShowClearButton;
        boolean z3 = this.isOrdinationType;
        StringBuilder sb = new StringBuilder("SomaXpCategoryFilterVO(id=");
        sb.append(str);
        sb.append(", type=");
        sb.append(type);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", labelRes=");
        sb.append(num);
        sb.append(", items=");
        sb.append(list);
        sb.append(", isQuickFilter=");
        sb.append(z);
        sb.append(", shouldShowClearButton=");
        sb.append(z2);
        sb.append(", isOrdinationType=");
        sb.append(z3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setShouldShowClearButton(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.shouldShowClearButton = z;
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setQuickFilter(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.isQuickFilter = z;
        int i5 = i2 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setItems(List<SomaXpCategoryFilterItemVO> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
        int i4 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final boolean isQuickFilter() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.isQuickFilter;
        int i4 = i3 + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean isOrdinationType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isOrdinationType;
        int i4 = i2 + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final Type getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 89;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Type type = this.type;
        int i5 = i2 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return type;
    }

    public final boolean getShouldShowClearButton() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.shouldShowClearButton;
        int i5 = i3 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final Integer getLabelRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.labelRes;
        int i5 = i2 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<SomaXpCategoryFilterItemVO> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.items;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 119;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        return i2 % 2 != 0 ? 1 : 0;
    }

    public final SomaXpCategoryFilterVO copy(String id, Type type, String label, Integer labelRes, List<SomaXpCategoryFilterItemVO> items, boolean isQuickFilter, boolean shouldShowClearButton, boolean isOrdinationType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(items, "");
        SomaXpCategoryFilterVO somaXpCategoryFilterVO = new SomaXpCategoryFilterVO(id, type, label, labelRes, items, isQuickFilter, shouldShowClearButton, isOrdinationType);
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return somaXpCategoryFilterVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isOrdinationType;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 66 / 0;
        }
        return z;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.shouldShowClearButton;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.isQuickFilter;
        int i4 = i3 + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final List<SomaXpCategoryFilterItemVO> component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<SomaXpCategoryFilterItemVO> list = this.items;
        int i4 = i2 + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SomaXpCategoryFilterVO> {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SomaXpCategoryFilterVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 95;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            SomaXpCategoryFilterVO[] somaXpCategoryFilterVOArrFlutterError = FlutterError(i);
            int i5 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return somaXpCategoryFilterVOArrFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static SomaXpCategoryFilterVO[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 1;
            IsEnabledMessageCompanion = i3 % 128;
            SomaXpCategoryFilterVO[] somaXpCategoryFilterVOArr = new SomaXpCategoryFilterVO[i];
            if (i3 % 2 == 0) {
                int i4 = 52 / 0;
            }
            return somaXpCategoryFilterVOArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SomaXpCategoryFilterVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 107;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            SomaXpCategoryFilterVO somaXpCategoryFilterVOIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = IsEnabledMessageCompanion + 41;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return somaXpCategoryFilterVOIsEnabledMessage;
        }

        private static SomaXpCategoryFilterVO IsEnabledMessage(Parcel parcel) {
            boolean z;
            boolean z2;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 == 0) {
                parcel.readString();
                Type.valueOf(parcel.readString());
                parcel.readString();
                parcel.readInt();
                num.hashCode();
                throw null;
            }
            String string = parcel.readString();
            Type typeValueOf = Type.valueOf(parcel.readString());
            String string2 = parcel.readString();
            Integer numValueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            int i4 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i4);
            int i5 = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            for (int i7 = 0; i7 != i4; i7++) {
                arrayList.add(SomaXpCategoryFilterItemVO.CREATOR.createFromParcel(parcel));
            }
            ArrayList arrayList2 = arrayList;
            if (parcel.readInt() != 0) {
                int i8 = IsEnabledMessage + 123;
                IsEnabledMessageCompanion = i8 % 128;
                z = i8 % 2 != 0;
            } else {
                z = false;
            }
            boolean z3 = parcel.readInt() != 0;
            if (parcel.readInt() != 0) {
                int i9 = IsEnabledMessage + 83;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                z2 = true;
            } else {
                z2 = false;
            }
            return new SomaXpCategoryFilterVO(string, typeValueOf, string2, numValueOf, arrayList2, z, z3, z2);
        }
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.labelRes;
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
        return num;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Type component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Type type = this.type;
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SomaXpCategoryFilterVO copy$default(SomaXpCategoryFilterVO somaXpCategoryFilterVO, String str, Type type, String str2, Integer num, List list, boolean z, boolean z2, boolean z3, int i, Object obj) {
        String str3;
        Type type2;
        boolean z4;
        boolean z5;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i3 + 51;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                String str4 = somaXpCategoryFilterVO.id;
                throw null;
            }
            str3 = somaXpCategoryFilterVO.id;
        } else {
            str3 = str;
        }
        if ((i & 2) != 0) {
            int i7 = ColorUtilsCompanion + 121;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                Type type3 = somaXpCategoryFilterVO.type;
                throw null;
            }
            type2 = somaXpCategoryFilterVO.type;
        } else {
            type2 = type;
        }
        String str5 = (i & 4) != 0 ? somaXpCategoryFilterVO.label : str2;
        Integer num2 = (i & 8) != 0 ? somaXpCategoryFilterVO.labelRes : num;
        List list2 = (i & 16) != 0 ? somaXpCategoryFilterVO.items : list;
        if ((i & 32) != 0) {
            int i8 = ColorUtilsCompanion + 61;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                boolean z6 = somaXpCategoryFilterVO.isQuickFilter;
                obj2.hashCode();
                throw null;
            }
            z4 = somaXpCategoryFilterVO.isQuickFilter;
        } else {
            z4 = z;
        }
        if ((i & 64) != 0) {
            z5 = somaXpCategoryFilterVO.shouldShowClearButton;
            int i9 = ColorUtilsCompanion + 115;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
        } else {
            z5 = z2;
        }
        return somaXpCategoryFilterVO.copy(str3, type2, str5, num2, list2, z4, z5, (i & 128) != 0 ? somaXpCategoryFilterVO.isOrdinationType : z3);
    }

    static {
        int i = ColorUtils + 11;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
