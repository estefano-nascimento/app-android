package br.com.xpinc.acquisition.components.bottomsheet.model;

import br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "", "", "title", "buttonTitle", "", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionTitleDescriptionVO;", "body", "Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "linkButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;)Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getButtonTitle", "Ljava/util/List;", "getBody", "Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "getLinkButton", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionBottomSheetVO {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final AcquisitionBottomSheetVO DEFAULT = new AcquisitionBottomSheetVO("", "", CollectionsKt.listOf(AcquisitionTitleDescriptionVO.INSTANCE.getDEFAULT()), AcquisitionButtonVO.INSTANCE.getDEFAULT());
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<AcquisitionTitleDescriptionVO> body;
    private final String buttonTitle;
    private final AcquisitionButtonVO linkButton;
    private final String title;

    public AcquisitionBottomSheetVO(String str, String str2, List<AcquisitionTitleDescriptionVO> list, AcquisitionButtonVO acquisitionButtonVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.buttonTitle = str2;
        this.body = list;
        this.linkButton = acquisitionButtonVO;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public final AcquisitionBottomSheetVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = FlutterError + 37;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                AcquisitionBottomSheetVO.access$getDEFAULT$cp();
                throw null;
            }
            AcquisitionBottomSheetVO acquisitionBottomSheetVOAccess$getDEFAULT$cp = AcquisitionBottomSheetVO.access$getDEFAULT$cp();
            int i3 = IsEnabledMessageCompanion + 37;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return acquisitionBottomSheetVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 51;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.buttonTitle;
        List<AcquisitionTitleDescriptionVO> list = this.body;
        AcquisitionButtonVO acquisitionButtonVO = this.linkButton;
        StringBuilder sb = new StringBuilder("AcquisitionBottomSheetVO(title=");
        sb.append(str);
        sb.append(", buttonTitle=");
        sb.append(str2);
        sb.append(", body=");
        sb.append(list);
        sb.append(", linkButton=");
        sb.append(acquisitionButtonVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 95;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            this.title.hashCode();
            this.buttonTitle.hashCode();
            this.body.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode = this.title.hashCode();
        int iHashCode2 = this.buttonTitle.hashCode();
        int iHashCode3 = this.body.hashCode();
        AcquisitionButtonVO acquisitionButtonVO = this.linkButton;
        if (acquisitionButtonVO == null) {
            i = 0;
        } else {
            int iHashCode4 = acquisitionButtonVO.hashCode();
            int i4 = FlutterError + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            i = iHashCode4;
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionButtonVO getLinkButton() {
        AcquisitionButtonVO acquisitionButtonVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            acquisitionButtonVO = this.linkButton;
            int i4 = 92 / 0;
        } else {
            acquisitionButtonVO = this.linkButton;
        }
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionButtonVO;
    }

    public final String getButtonTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonTitle;
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<AcquisitionTitleDescriptionVO> getBody() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<AcquisitionTitleDescriptionVO> list = this.body;
        int i5 = i3 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r2 = r2 + 7;
        br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.FlutterError = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title)) == true) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.buttonTitle, r6.buttonTitle) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.body, r6.body) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        r6 = br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.FlutterError + 25;
        br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.IsEnabledMessageCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.linkButton, r6.linkButton) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        r6 = br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.FlutterError + 15;
        r1 = r6 % 128;
        br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.IsEnabledMessageCompanion = r1;
        r6 = r6 % 2;
        r1 = r1 + 111;
        br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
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
            int r1 = br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.FlutterError
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 24
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO
            if (r1 != 0) goto L25
            int r2 = r2 + 7
            int r6 = r2 % 128
            br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.FlutterError = r6
            int r2 = r2 % r0
            return r4
        L25:
            br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO r6 = (br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO) r6
            java.lang.String r1 = r5.title
            java.lang.String r2 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ r3
            if (r1 == r3) goto L5d
            java.lang.String r1 = r5.buttonTitle
            java.lang.String r2 = r6.buttonTitle
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3d
            return r4
        L3d:
            java.util.List<br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionTitleDescriptionVO> r1 = r5.body
            java.util.List<br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionTitleDescriptionVO> r2 = r6.body
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L51
            int r6 = br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.FlutterError
            int r6 = r6 + 25
            int r1 = r6 % 128
            br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            return r4
        L51:
            br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO r0 = r5.linkButton
            br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO r6 = r6.linkButton
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L5c
            return r4
        L5c:
            return r3
        L5d:
            int r6 = br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.FlutterError
            int r6 = r6 + 15
            int r1 = r6 % 128
            br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            int r1 = r1 + 111
            int r6 = r1 % 128
            br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.FlutterError = r6
            int r1 = r1 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO.equals(java.lang.Object):boolean");
    }

    public final AcquisitionBottomSheetVO copy(String title, String buttonTitle, List<AcquisitionTitleDescriptionVO> body, AcquisitionButtonVO linkButton) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(buttonTitle, "");
        Intrinsics.checkNotNullParameter(body, "");
        AcquisitionBottomSheetVO acquisitionBottomSheetVO = new AcquisitionBottomSheetVO(title, buttonTitle, body, linkButton);
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionBottomSheetVO;
    }

    public final AcquisitionButtonVO component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.linkButton;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<AcquisitionTitleDescriptionVO> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<AcquisitionTitleDescriptionVO> list = this.body;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.buttonTitle;
            int i4 = 15 / 0;
        } else {
            str = this.buttonTitle;
        }
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionBottomSheetVO copy$default(AcquisitionBottomSheetVO acquisitionBottomSheetVO, String str, String str2, List list, AcquisitionButtonVO acquisitionButtonVO, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 1;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                String str3 = acquisitionBottomSheetVO.title;
                throw null;
            }
            str = acquisitionBottomSheetVO.title;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 113;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                str2 = acquisitionBottomSheetVO.buttonTitle;
                int i5 = 7 / 0;
            } else {
                str2 = acquisitionBottomSheetVO.buttonTitle;
            }
        }
        if ((i & 4) != 0) {
            int i6 = FlutterError + 95;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                List<AcquisitionTitleDescriptionVO> list2 = acquisitionBottomSheetVO.body;
                obj2.hashCode();
                throw null;
            }
            list = acquisitionBottomSheetVO.body;
        }
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessageCompanion + 51;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            acquisitionButtonVO = acquisitionBottomSheetVO.linkButton;
        }
        return acquisitionBottomSheetVO.copy(str, str2, list, acquisitionButtonVO);
    }

    public static final /* synthetic */ AcquisitionBottomSheetVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return DEFAULT;
        }
        throw null;
    }
}
