package br.com.xpinc.credit.rotativeloan.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001&B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000bJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000bR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO;", "Landroid/os/Parcelable;", "", "navigationTitle", "title", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO$InfoDescriptionItem;", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getNavigationTitle", "getTitle", "Ljava/util/List;", "getDescription", "InfoDescriptionItem"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanHomeInfoVO implements Parcelable {
    public static final Parcelable.Creator<RotativeLoanHomeInfoVO> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final List<InfoDescriptionItem> description;
    private final String navigationTitle;
    private final String title;

    public RotativeLoanHomeInfoVO(String str, String str2, List<InfoDescriptionItem> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.navigationTitle = str;
        this.title = str2;
        this.description = list;
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO$InfoDescriptionItem;", "Landroid/os/Parcelable;", "", "label", "accessibilityLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO$InfoDescriptionItem;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getLabel", "getAccessibilityLabel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InfoDescriptionItem implements Parcelable {
        public static final Parcelable.Creator<InfoDescriptionItem> CREATOR = new Creator();
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final String accessibilityLabel;
        private final String label;

        public InfoDescriptionItem(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.accessibilityLabel = str2;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 79;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            if (i3 == 0) {
                dest.writeString(this.label);
                dest.writeString(this.accessibilityLabel);
                throw null;
            }
            dest.writeString(this.label);
            dest.writeString(this.accessibilityLabel);
            int i4 = FlutterError + 93;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.accessibilityLabel;
            StringBuilder sb = new StringBuilder("InfoDescriptionItem(label=");
            sb.append(str);
            sb.append(", accessibilityLabel=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 57;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.label.hashCode() * 31) + this.accessibilityLabel.hashCode();
            int i4 = IsEnabledMessageCompanion + 15;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = FlutterError + 81;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.label;
            int i4 = i3 + 23;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getAccessibilityLabel() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 69;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                str = this.accessibilityLabel;
                int i4 = 70 / 0;
            } else {
                str = this.accessibilityLabel;
            }
            int i5 = i3 + 11;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO.InfoDescriptionItem) != false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r2 = r2 + 85;
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO.InfoDescriptionItem.IsEnabledMessageCompanion = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
        
            r6 = (br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO.InfoDescriptionItem) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.label, r6.label) == false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.accessibilityLabel, r6.accessibilityLabel) != false) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
        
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
                int r1 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO.InfoDescriptionItem.IsEnabledMessageCompanion
                int r1 = r1 + 61
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO.InfoDescriptionItem.FlutterError = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 != 0) goto L16
                r1 = 46
                int r1 = r1 / r4
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r3
            L19:
                boolean r1 = r6 instanceof br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO.InfoDescriptionItem
                if (r1 != 0) goto L25
                int r2 = r2 + 85
                int r6 = r2 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO.InfoDescriptionItem.IsEnabledMessageCompanion = r6
                int r2 = r2 % r0
                return r4
            L25:
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO$InfoDescriptionItem r6 = (br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO.InfoDescriptionItem) r6
                java.lang.String r0 = r5.label
                java.lang.String r1 = r6.label
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 == 0) goto L3d
                java.lang.String r0 = r5.accessibilityLabel
                java.lang.String r6 = r6.accessibilityLabel
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r6 != 0) goto L3c
                return r4
            L3c:
                return r3
            L3d:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO.InfoDescriptionItem.equals(java.lang.Object):boolean");
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<InfoDescriptionItem> {
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ InfoDescriptionItem[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 79;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InfoDescriptionItem[] infoDescriptionItemArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                int i5 = ColorUtils + 95;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return infoDescriptionItemArrIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static InfoDescriptionItem[] IsEnabledMessageCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 115;
                ColorUtils = i3 % 128;
                InfoDescriptionItem[] infoDescriptionItemArr = new InfoDescriptionItem[i];
                if (i3 % 2 != 0) {
                    int i4 = 63 / 0;
                }
                return infoDescriptionItemArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ InfoDescriptionItem createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 101;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                InfoDescriptionItem infoDescriptionItemColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = ColorUtils + 17;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return infoDescriptionItemColorUtilsCompanion;
                }
                throw null;
            }

            private static InfoDescriptionItem ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                InfoDescriptionItem infoDescriptionItem = new InfoDescriptionItem(parcel.readString(), parcel.readString());
                int i2 = IsEnabledMessageCompanion + 29;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return infoDescriptionItem;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2 == 0 ? 1 : 0;
            int i5 = i3 + 123;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final InfoDescriptionItem copy(String label, String accessibilityLabel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(accessibilityLabel, "");
            InfoDescriptionItem infoDescriptionItem = new InfoDescriptionItem(label, accessibilityLabel);
            int i2 = FlutterError + 35;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return infoDescriptionItem;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 79;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.accessibilityLabel;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 115;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 115;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ InfoDescriptionItem copy$default(InfoDescriptionItem infoDescriptionItem, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 49;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    str = infoDescriptionItem.label;
                    int i4 = 31 / 0;
                } else {
                    str = infoDescriptionItem.label;
                }
            }
            if ((i & 2) != 0) {
                int i5 = FlutterError + 75;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    String str3 = infoDescriptionItem.accessibilityLabel;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str2 = infoDescriptionItem.accessibilityLabel;
            }
            return infoDescriptionItem.copy(str, str2);
        }

        static {
            int i = ColorUtils + 17;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.navigationTitle);
        dest.writeString(this.title);
        List<InfoDescriptionItem> list = this.description;
        dest.writeInt(list.size());
        Iterator<InfoDescriptionItem> it = list.iterator();
        while (it.hasNext()) {
            int i2 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                it.next().writeToParcel(dest, flags);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            it.next().writeToParcel(dest, flags);
            int i3 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.navigationTitle;
        String str2 = this.title;
        List<InfoDescriptionItem> list = this.description;
        StringBuilder sb = new StringBuilder("RotativeLoanHomeInfoVO(navigationTitle=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.navigationTitle.hashCode();
        return i3 == 0 ? ((iHashCode % 34) + this.title.hashCode() + 59) * this.description.hashCode() : (((iHashCode * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 95 / 0;
        }
        return str;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.navigationTitle;
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 44 / 0;
        }
        return str;
    }

    public final List<InfoDescriptionItem> getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof RotativeLoanHomeInfoVO)) {
            int i4 = IsEnabledMessage;
            int i5 = i4 + 107;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 9;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 94 / 0;
            }
            return false;
        }
        RotativeLoanHomeInfoVO rotativeLoanHomeInfoVO = (RotativeLoanHomeInfoVO) other;
        if (!Intrinsics.areEqual(this.navigationTitle, rotativeLoanHomeInfoVO.navigationTitle) || !Intrinsics.areEqual(this.title, rotativeLoanHomeInfoVO.title) || !Intrinsics.areEqual(this.description, rotativeLoanHomeInfoVO.description)) {
            return false;
        }
        int i9 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RotativeLoanHomeInfoVO> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RotativeLoanHomeInfoVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 119;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            RotativeLoanHomeInfoVO[] rotativeLoanHomeInfoVOArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = ColorUtils + 71;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return rotativeLoanHomeInfoVOArrIsEnabledMessage;
            }
            throw null;
        }

        private static RotativeLoanHomeInfoVO[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 15;
            ColorUtils = i4 % 128;
            RotativeLoanHomeInfoVO[] rotativeLoanHomeInfoVOArr = new RotativeLoanHomeInfoVO[i];
            if (i4 % 2 != 0) {
                throw null;
            }
            int i5 = i3 + 33;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return rotativeLoanHomeInfoVOArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RotativeLoanHomeInfoVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            RotativeLoanHomeInfoVO rotativeLoanHomeInfoVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            if (i3 != 0) {
                int i4 = 94 / 0;
            }
            return rotativeLoanHomeInfoVOIsEnabledMessageCompanion;
        }

        private static RotativeLoanHomeInfoVO IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = ColorUtils + 39;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 0;
            while (i5 != i2) {
                int i6 = IsEnabledMessageCompanion + 95;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    arrayList.add(InfoDescriptionItem.CREATOR.createFromParcel(parcel));
                    i5 += 57;
                } else {
                    arrayList.add(InfoDescriptionItem.CREATOR.createFromParcel(parcel));
                    i5++;
                }
            }
            RotativeLoanHomeInfoVO rotativeLoanHomeInfoVO = new RotativeLoanHomeInfoVO(string, string2, arrayList);
            int i7 = ColorUtils + 89;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 64 / 0;
            }
            return rotativeLoanHomeInfoVO;
        }
    }

    public final RotativeLoanHomeInfoVO copy(String navigationTitle, String title, List<InfoDescriptionItem> description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        RotativeLoanHomeInfoVO rotativeLoanHomeInfoVO = new RotativeLoanHomeInfoVO(navigationTitle, title, description);
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanHomeInfoVO;
        }
        throw null;
    }

    public final List<InfoDescriptionItem> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<InfoDescriptionItem> list = this.description;
        int i4 = i3 + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.navigationTitle;
        int i4 = i2 + 31;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanHomeInfoVO copy$default(RotativeLoanHomeInfoVO rotativeLoanHomeInfoVO, String str, String str2, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 79;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = rotativeLoanHomeInfoVO.navigationTitle;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 125;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str2 = rotativeLoanHomeInfoVO.title;
            if (i6 != 0) {
                int i7 = 83 / 0;
            }
        }
        if ((i & 4) != 0) {
            list = rotativeLoanHomeInfoVO.description;
        }
        RotativeLoanHomeInfoVO rotativeLoanHomeInfoVOCopy = rotativeLoanHomeInfoVO.copy(str, str2, list);
        int i8 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return rotativeLoanHomeInfoVOCopy;
    }

    static {
        int i = IsEnabledMessageCompanion + 37;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
