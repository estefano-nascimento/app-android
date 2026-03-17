package br.com.xpinc.acquisition.components.actioncell.model;

import br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0012J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJd\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b.\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b/\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b1\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b2\u0010\u0012R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b4\u0010\u001d"}, d2 = {"Lbr/com/xpinc/acquisition/components/actioncell/model/AcquisitionActionCellVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "", "uniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "styles", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "action", "title", "description", "", "hasDivisor", "image", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;", "analytics", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "component3", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "component4", "component5", "component6", "()Z", "component7", "component8", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;)Lbr/com/xpinc/acquisition/components/actioncell/model/AcquisitionActionCellVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getStyles", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "getAction", "getTitle", "getDescription", "Z", "getHasDivisor", "getImage", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionComponentAnalyticsVO;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionActionCellVO implements AcquisitionComponentVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final AcquisitionActionVO action;
    private final AcquisitionComponentAnalyticsVO analytics;
    private final String description;
    private final boolean hasDivisor;
    private final String image;
    private final AcquisitionComponentStylesVO styles;
    private final String title;
    private final String uniqueId;

    public AcquisitionActionCellVO(String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, AcquisitionActionVO acquisitionActionVO, String str2, String str3, boolean z, String str4, AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesVO, "");
        Intrinsics.checkNotNullParameter(acquisitionActionVO, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.uniqueId = str;
        this.styles = acquisitionComponentStylesVO;
        this.action = acquisitionActionVO;
        this.title = str2;
        this.description = str3;
        this.hasDivisor = z;
        this.image = str4;
        this.analytics = acquisitionComponentAnalyticsVO;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionActionCellVO(String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, AcquisitionActionVO acquisitionActionVO, String str2, String str3, boolean z, String str4, AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO2;
        String str5 = (i & 64) != 0 ? null : str4;
        if ((i & 128) != 0) {
            int i2 = ColorUtilsCompanion + 121;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 71;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            acquisitionComponentAnalyticsVO2 = null;
        } else {
            acquisitionComponentAnalyticsVO2 = acquisitionComponentAnalyticsVO;
        }
        this(str, acquisitionComponentStylesVO, acquisitionActionVO, str2, str3, z, str5, acquisitionComponentAnalyticsVO2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        AcquisitionActionVO acquisitionActionVO = this.action;
        String str2 = this.title;
        String str3 = this.description;
        boolean z = this.hasDivisor;
        String str4 = this.image;
        AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO = this.analytics;
        StringBuilder sb = new StringBuilder("AcquisitionActionCellVO(uniqueId=");
        sb.append(str);
        sb.append(", styles=");
        sb.append(acquisitionComponentStylesVO);
        sb.append(", action=");
        sb.append(acquisitionActionVO);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", hasDivisor=");
        sb.append(z);
        sb.append(", image=");
        sb.append(str4);
        sb.append(", analytics=");
        sb.append(acquisitionComponentAnalyticsVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.uniqueId.hashCode();
        int iHashCode3 = this.styles.hashCode();
        int iHashCode4 = this.action.hashCode();
        int iHashCode5 = this.title.hashCode();
        int iHashCode6 = this.description.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.hasDivisor);
        String str = this.image;
        int iHashCode7 = 0;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO = this.analytics;
        if (acquisitionComponentAnalyticsVO != null) {
            int i3 = ColorUtilsCompanion + 3;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode7 = acquisitionComponentAnalyticsVO.hashCode();
        }
        int i5 = (((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iM) * 31) + iHashCode) * 31) + iHashCode7;
        int i6 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public final AcquisitionComponentStylesVO getStyles() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i4 = i2 + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionComponentStylesVO;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.image;
        int i4 = i3 + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean getHasDivisor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.hasDivisor;
        if (i3 != 0) {
            int i4 = 29 / 0;
        }
        return z;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final AcquisitionComponentAnalyticsVO getAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionActionVO getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.uniqueId, r6.uniqueId) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r6 = br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion + 41;
        br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.styles, r6.styles) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        r6 = br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion + 37;
        br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.action, r6.action) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        r6 = br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion + 49;
        br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        if ((r6 % 2) == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        if (r5.hasDivisor == r6.hasDivisor) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r6 = br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion + 19;
        r1 = r6 % 128;
        br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion = r1;
        r6 = r6 % 2;
        r1 = r1 + 65;
        br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
    
        if ((r1 % 2) == 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0094, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0096, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.image, r6.image) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a1, code lost:
    
        r6 = br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion + 57;
        br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00aa, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b3, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.analytics, r6.analytics) != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b5, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b6, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 75;
        br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion
            int r2 = r1 + 121
            int r3 = r2 % 128
            br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 50
            int r2 = r2 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r1 = r1 + 75
            int r6 = r1 % 128
            br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion = r6
            int r1 = r1 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO r6 = (br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO) r6
            java.lang.String r1 = r5.uniqueId
            java.lang.String r2 = r6.uniqueId
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3b
            int r6 = br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion
            int r6 = r6 + 41
            int r1 = r6 % 128
            br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            return r4
        L3b:
            br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO r1 = r5.styles
            br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO r2 = r6.styles
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L4f
            int r6 = br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion
            int r6 = r6 + 37
            int r1 = r6 % 128
            br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r4
        L4f:
            br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO r1 = r5.action
            br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO r2 = r6.action
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L66
            int r6 = br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion
            int r6 = r6 + 49
            int r1 = r6 % 128
            br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L65
            return r3
        L65:
            return r4
        L66:
            java.lang.String r1 = r5.title
            java.lang.String r2 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L71
            return r4
        L71:
            java.lang.String r1 = r5.description
            java.lang.String r2 = r6.description
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L7c
            return r4
        L7c:
            boolean r1 = r5.hasDivisor
            boolean r2 = r6.hasDivisor
            if (r1 == r2) goto L97
            int r6 = br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion
            int r6 = r6 + 19
            int r1 = r6 % 128
            br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            int r1 = r1 + 65
            int r6 = r1 % 128
            br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion = r6
            int r1 = r1 % r0
            if (r1 == 0) goto L95
            return r4
        L95:
            r6 = 0
            throw r6
        L97:
            java.lang.String r1 = r5.image
            java.lang.String r2 = r6.image
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto Lab
            int r6 = br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.IsEnabledMessageCompanion
            int r6 = r6 + 57
            int r1 = r6 % 128
            br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r4
        Lab:
            br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO r0 = r5.analytics
            br.com.xpinc.acquisition.analytics.model.AcquisitionComponentAnalyticsVO r6 = r6.analytics
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto Lb6
            return r4
        Lb6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.actioncell.model.AcquisitionActionCellVO.equals(java.lang.Object):boolean");
    }

    public final AcquisitionActionCellVO copy(String uniqueId, AcquisitionComponentStylesVO styles, AcquisitionActionVO action, String title, String description, boolean hasDivisor, String image, AcquisitionComponentAnalyticsVO analytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        AcquisitionActionCellVO acquisitionActionCellVO = new AcquisitionActionCellVO(uniqueId, styles, action, title, description, hasDivisor, image, analytics);
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionActionCellVO;
    }

    public final AcquisitionComponentAnalyticsVO component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO = this.analytics;
        int i4 = i3 + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionComponentAnalyticsVO;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.image;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.hasDivisor;
        int i4 = i2 + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.description;
            int i4 = 37 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final AcquisitionActionVO component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionActionVO acquisitionActionVO = this.action;
        int i5 = i3 + 87;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionActionVO;
        }
        throw null;
    }

    public final AcquisitionComponentStylesVO component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i3 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return acquisitionComponentStylesVO;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.uniqueId;
        int i5 = i3 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionActionCellVO copy$default(AcquisitionActionCellVO acquisitionActionCellVO, String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, AcquisitionActionVO acquisitionActionVO, String str2, String str3, boolean z, String str4, AcquisitionComponentAnalyticsVO acquisitionComponentAnalyticsVO, int i, Object obj) {
        AcquisitionActionVO acquisitionActionVO2;
        String str5;
        int i2 = 2 % 2;
        String str6 = (i & 1) != 0 ? acquisitionActionCellVO.uniqueId : str;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO2 = (i & 2) != 0 ? acquisitionActionCellVO.styles : acquisitionComponentStylesVO;
        if ((i & 4) != 0) {
            acquisitionActionVO2 = acquisitionActionCellVO.action;
            int i3 = ColorUtilsCompanion + 67;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            acquisitionActionVO2 = acquisitionActionVO;
        }
        String str7 = (i & 8) != 0 ? acquisitionActionCellVO.title : str2;
        if ((i & 16) != 0) {
            int i5 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                str5 = acquisitionActionCellVO.description;
                int i6 = 12 / 0;
            } else {
                str5 = acquisitionActionCellVO.description;
            }
        } else {
            str5 = str3;
        }
        AcquisitionActionCellVO acquisitionActionCellVOCopy = acquisitionActionCellVO.copy(str6, acquisitionComponentStylesVO2, acquisitionActionVO2, str7, str5, (i & 32) != 0 ? acquisitionActionCellVO.hasDivisor : z, (i & 64) != 0 ? acquisitionActionCellVO.image : str4, (i & 128) != 0 ? acquisitionActionCellVO.analytics : acquisitionComponentAnalyticsVO);
        int i7 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return acquisitionActionCellVOCopy;
    }
}
