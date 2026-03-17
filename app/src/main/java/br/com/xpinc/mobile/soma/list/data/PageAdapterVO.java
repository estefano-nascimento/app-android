package br.com.xpinc.mobile.soma.list.data;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J@\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0010J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0010J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000eJ\u001d\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u0012R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/PageAdapterVO;", "Landroid/os/Parcelable;", "", "title", "", "sequence", "Lbr/com/xpinc/mobile/soma/list/data/PageConfig;", "pageConfig", "", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO;", "sections", "<init>", "(Ljava/lang/String;ILbr/com/xpinc/mobile/soma/list/data/PageConfig;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Lbr/com/xpinc/mobile/soma/list/data/PageConfig;", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;ILbr/com/xpinc/mobile/soma/list/data/PageConfig;Ljava/util/List;)Lbr/com/xpinc/mobile/soma/list/data/PageAdapterVO;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "I", "getSequence", "Lbr/com/xpinc/mobile/soma/list/data/PageConfig;", "getPageConfig", "Ljava/util/List;", "getSections"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PageAdapterVO implements Parcelable {
    public static final Parcelable.Creator<PageAdapterVO> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final PageConfig pageConfig;
    private final List<SomaXpListItemVO> sections;
    private final int sequence;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public PageAdapterVO(String str, int i, PageConfig pageConfig, List<? extends SomaXpListItemVO> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.sequence = i;
        this.pageConfig = pageConfig;
        this.sections = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PageAdapterVO(String str, int i, PageConfig pageConfig, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 4) != 0) {
            int i3 = FlutterError + 13;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = i4 + 19;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            pageConfig = null;
        }
        this(str, i, pageConfig, list);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeInt(this.sequence);
        PageConfig pageConfig = this.pageConfig;
        if (pageConfig == null) {
            int i2 = FlutterError + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            pageConfig.writeToParcel(dest, flags);
        }
        List<SomaXpListItemVO> list = this.sections;
        dest.writeInt(list.size());
        Iterator<SomaXpListItemVO> it = list.iterator();
        while (it.hasNext()) {
            int i4 = IsEnabledMessageCompanion + 59;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                dest.writeParcelable(it.next(), flags);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            dest.writeParcelable(it.next(), flags);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        int i2 = this.sequence;
        PageConfig pageConfig = this.pageConfig;
        List<SomaXpListItemVO> list = this.sections;
        StringBuilder sb = new StringBuilder("PageAdapterVO(title=");
        sb.append(str);
        sb.append(", sequence=");
        sb.append(i2);
        sb.append(", pageConfig=");
        sb.append(pageConfig);
        sb.append(", sections=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035 A[PHI: r1 r3 r4
      0x0035: PHI (r1v14 int) = (r1v5 int), (r1v16 int) binds: [B:8:0x0029, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r3v3 int) = (r3v0 int), (r3v4 int) binds: [B:8:0x0029, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r4v4 br.com.xpinc.mobile.soma.list.data.PageConfig) = (r4v0 br.com.xpinc.mobile.soma.list.data.PageConfig), (r4v5 br.com.xpinc.mobile.soma.list.data.PageConfig) binds: [B:8:0x0029, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r1 r3
      0x002b: PHI (r1v6 int) = (r1v5 int), (r1v16 int) binds: [B:8:0x0029, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x002b: PHI (r3v1 int) = (r3v0 int), (r3v4 int) binds: [B:8:0x0029, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.list.data.PageAdapterVO.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1f
            java.lang.String r1 = r6.title
            int r1 = r1.hashCode()
            int r3 = r6.sequence
            br.com.xpinc.mobile.soma.list.data.PageConfig r4 = r6.pageConfig
            r5 = 81
            int r5 = r5 / r2
            if (r4 != 0) goto L35
            goto L2b
        L1f:
            java.lang.String r1 = r6.title
            int r1 = r1.hashCode()
            int r3 = r6.sequence
            br.com.xpinc.mobile.soma.list.data.PageConfig r4 = r6.pageConfig
            if (r4 != 0) goto L35
        L2b:
            int r4 = br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion
            int r4 = r4 + 61
            int r5 = r4 % 128
            br.com.xpinc.mobile.soma.list.data.PageAdapterVO.FlutterError = r5
            int r4 = r4 % r0
            goto L39
        L35:
            int r2 = r4.hashCode()
        L39:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.util.List<br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO> r0 = r6.sections
            int r0 = r0.hashCode()
            int r1 = r1 + r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.list.data.PageAdapterVO.hashCode():int");
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getSequence() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.sequence;
        int i6 = i2 + 3;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 44 / 0;
        }
        return i5;
    }

    public final List<SomaXpListItemVO> getSections() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<SomaXpListItemVO> list = this.sections;
        int i4 = i3 + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final PageConfig getPageConfig() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        PageConfig pageConfig = this.pageConfig;
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 44 / 0;
        }
        return pageConfig;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.mobile.soma.list.data.PageAdapterVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r2 = r2 + 113;
        br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.mobile.soma.list.data.PageAdapterVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5.sequence == r6.sequence) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r6 = br.com.xpinc.mobile.soma.list.data.PageAdapterVO.FlutterError;
        r1 = r6 + 123;
        br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
        r6 = r6 + 63;
        br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.pageConfig, r6.pageConfig) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        r6 = br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion + 67;
        br.com.xpinc.mobile.soma.list.data.PageAdapterVO.FlutterError = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if ((r6 % 2) == 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.sections, r6.sections) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        r6 = br.com.xpinc.mobile.soma.list.data.PageAdapterVO.FlutterError + 95;
        br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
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
            int r1 = br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.list.data.PageAdapterVO.FlutterError = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 77
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.mobile.soma.list.data.PageAdapterVO
            if (r1 != 0) goto L25
            int r2 = r2 + 113
            int r6 = r2 % 128
            br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion = r6
            int r2 = r2 % r0
            return r4
        L25:
            br.com.xpinc.mobile.soma.list.data.PageAdapterVO r6 = (br.com.xpinc.mobile.soma.list.data.PageAdapterVO) r6
            java.lang.String r1 = r5.title
            java.lang.String r2 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L32
            return r4
        L32:
            int r1 = r5.sequence
            int r2 = r6.sequence
            if (r1 == r2) goto L49
            int r6 = br.com.xpinc.mobile.soma.list.data.PageAdapterVO.FlutterError
            int r1 = r6 + 123
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            int r6 = r6 + 63
            int r1 = r6 % 128
            br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            return r4
        L49:
            br.com.xpinc.mobile.soma.list.data.PageConfig r1 = r5.pageConfig
            br.com.xpinc.mobile.soma.list.data.PageConfig r2 = r6.pageConfig
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L60
            int r6 = br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion
            int r6 = r6 + 67
            int r1 = r6 % 128
            br.com.xpinc.mobile.soma.list.data.PageAdapterVO.FlutterError = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L5f
            return r3
        L5f:
            return r4
        L60:
            java.util.List<br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO> r1 = r5.sections
            java.util.List<br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO> r6 = r6.sections
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 == 0) goto L74
            int r6 = br.com.xpinc.mobile.soma.list.data.PageAdapterVO.FlutterError
            int r6 = r6 + 95
            int r1 = r6 % 128
            br.com.xpinc.mobile.soma.list.data.PageAdapterVO.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            return r3
        L74:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.list.data.PageAdapterVO.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 93 / 0;
        }
        return 0;
    }

    public final PageAdapterVO copy(String title, int sequence, PageConfig pageConfig, List<? extends SomaXpListItemVO> sections) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(sections, "");
        PageAdapterVO pageAdapterVO = new PageAdapterVO(title, sequence, pageConfig, sections);
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 81 / 0;
        }
        return pageAdapterVO;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PageAdapterVO> {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PageAdapterVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            PageAdapterVO[] pageAdapterVOArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return pageAdapterVOArrColorUtilsCompanion;
        }

        private static PageAdapterVO[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 7;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            PageAdapterVO[] pageAdapterVOArr = new PageAdapterVO[i];
            int i6 = i4 + 95;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return pageAdapterVOArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PageAdapterVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                IsEnabledMessage(parcel);
                throw null;
            }
            PageAdapterVO pageAdapterVOIsEnabledMessage = IsEnabledMessage(parcel);
            int i3 = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return pageAdapterVOIsEnabledMessage;
            }
            obj.hashCode();
            throw null;
        }

        private static PageAdapterVO IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 != 0) {
                parcel.readString();
                parcel.readInt();
                parcel.readInt();
                pageConfig.hashCode();
                throw null;
            }
            String string = parcel.readString();
            int i4 = parcel.readInt();
            PageConfig pageConfigCreateFromParcel = parcel.readInt() != 0 ? PageConfig.CREATOR.createFromParcel(parcel) : null;
            int i5 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                int i7 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                arrayList.add(parcel.readParcelable(PageAdapterVO.class.getClassLoader()));
            }
            return new PageAdapterVO(string, i4, pageConfigCreateFromParcel, arrayList);
        }
    }

    public final List<SomaXpListItemVO> component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<SomaXpListItemVO> list = this.sections;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final PageConfig component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PageConfig pageConfig = this.pageConfig;
        int i4 = i2 + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pageConfig;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.sequence;
        int i6 = i2 + 11;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageAdapterVO copy$default(PageAdapterVO pageAdapterVO, String str, int i, PageConfig pageConfig, List list, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion + 39;
        int i5 = i4 % 128;
        FlutterError = i5;
        int i6 = i4 % 2;
        if ((i2 & 1) != 0) {
            str = pageAdapterVO.title;
        }
        if ((i2 & 2) != 0) {
            int i7 = i5 + 53;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            i = pageAdapterVO.sequence;
        }
        if ((i2 & 4) != 0) {
            pageConfig = pageAdapterVO.pageConfig;
        }
        if ((i2 & 8) != 0) {
            list = pageAdapterVO.sections;
        }
        return pageAdapterVO.copy(str, i, pageConfig, list);
    }

    static {
        int i = ColorUtils + 113;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
