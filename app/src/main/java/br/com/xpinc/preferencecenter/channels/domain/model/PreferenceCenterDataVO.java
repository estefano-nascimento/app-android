package br.com.xpinc.preferencecenter.channels.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\b\n\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t\u0082\u0001\b\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "<init>", "()V", "", "isEnabled", "Z", "()Z", "setEnabled", "(Z)V", "ChannelSelectAll", "ChannelTitle", "ChannelDescription", "ChannelItem", "ChannelItemSingleChannel", "ChannelItemInvisible", "PreferenceCenterDialogCard", "PreferenceCenterLinkText", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelDescription;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItem;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItemInvisible;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItemSingleChannel;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelSelectAll;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelTitle;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$PreferenceCenterDialogCard;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$PreferenceCenterLinkText;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class PreferenceCenterDataVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private boolean isEnabled;

    private PreferenceCenterDataVO() {
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ<\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\"\u0010\u0006\u001a\u00020\u00058\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b \u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelSelectAll;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "title", "description", "", "isEnabled", "analyticsKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelSelectAll;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "Z", "setEnabled", "(Z)V", "getAnalyticsKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ChannelSelectAll extends PreferenceCenterDataVO {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final String analyticsKey;
        private final String description;
        private boolean isEnabled;
        private final String title;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ChannelSelectAll(String str, String str2, boolean z, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 9;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 55;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
                str2 = null;
            }
            this(str, str2, z, (i & 8) != 0 ? null : str3);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChannelSelectAll(String str, String str2, boolean z, String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.title = str;
            this.description = str2;
            this.isEnabled = z;
            this.analyticsKey = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.description;
            boolean z = this.isEnabled;
            String str3 = this.analyticsKey;
            StringBuilder sb = new StringBuilder("ChannelSelectAll(title=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", isEnabled=");
            sb.append(z);
            sb.append(", analyticsKey=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        @Override // br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO
        public final void setEnabled(boolean z) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 125;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            this.isEnabled = z;
            int i5 = i2 + 83;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }

        @Override // br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO
        public final boolean isEnabled() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 73;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            boolean z = this.isEnabled;
            int i5 = i3 + 87;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 29 / 0;
            }
            return z;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int iHashCode2 = this.title.hashCode();
            String str = this.description;
            int iHashCode3 = 0;
            if (str == null) {
                int i2 = IsEnabledMessage + 47;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
                int i4 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
            int iM = UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
            String str2 = this.analyticsKey;
            if (str2 != null) {
                int i6 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    str2.hashCode();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                iHashCode3 = str2.hashCode();
            }
            return (((((iHashCode2 * 31) + iHashCode) * 31) + iM) * 31) + iHashCode3;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 25;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 85;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getDescription() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                str = this.description;
                int i4 = 84 / 0;
            } else {
                str = this.description;
            }
            int i5 = i3 + 33;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getAnalyticsKey() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.analyticsKey;
            int i5 = i3 + 109;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof ChannelSelectAll)) {
                int i4 = IsEnabledMessage + 15;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            ChannelSelectAll channelSelectAll = (ChannelSelectAll) other;
            if (!Intrinsics.areEqual(this.title, channelSelectAll.title)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.description, channelSelectAll.description)) {
                int i6 = IsEnabledMessage + 17;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (this.isEnabled != channelSelectAll.isEnabled) {
                return false;
            }
            if (Intrinsics.areEqual(this.analyticsKey, channelSelectAll.analyticsKey)) {
                return true;
            }
            int i8 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ChannelSelectAll copy(String title, String description, boolean isEnabled, String analyticsKey) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            ChannelSelectAll channelSelectAll = new ChannelSelectAll(title, description, isEnabled, analyticsKey);
            int i2 = IsEnabledMessageCompanion + 121;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 90 / 0;
            }
            return channelSelectAll;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 45;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.analyticsKey;
            int i5 = i3 + 97;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 79;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.isEnabled;
            int i5 = i2 + 115;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 9 / 0;
            }
            return z;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 69;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 113;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 105;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 103;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ ChannelSelectAll copy$default(ChannelSelectAll channelSelectAll, String str, String str2, boolean z, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            Object obj2 = null;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 37;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    String str4 = channelSelectAll.title;
                    throw null;
                }
                str = channelSelectAll.title;
            }
            if ((i & 2) != 0) {
                int i4 = IsEnabledMessageCompanion + 77;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    str2 = channelSelectAll.description;
                    int i5 = 31 / 0;
                } else {
                    str2 = channelSelectAll.description;
                }
            }
            if ((i & 4) != 0) {
                int i6 = IsEnabledMessage + 49;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    boolean z2 = channelSelectAll.isEnabled;
                    obj2.hashCode();
                    throw null;
                }
                z = channelSelectAll.isEnabled;
            }
            if ((i & 8) != 0) {
                str3 = channelSelectAll.analyticsKey;
                int i7 = IsEnabledMessage + 51;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
            return channelSelectAll.copy(str, str2, z, str3);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelTitle;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "text", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelTitle;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ChannelTitle extends PreferenceCenterDataVO {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChannelTitle(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.text = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.text;
            StringBuilder sb = new StringBuilder("ChannelTitle(text=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 31;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 89;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.text;
            if (i3 == 0) {
                return str.hashCode();
            }
            str.hashCode();
            throw null;
        }

        public final String getText() {
            int i = 2 % 2;
            int i2 = ColorUtils + 73;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.text;
            int i4 = i3 + 35;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 52 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 91;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return true;
                }
                throw null;
            }
            if (other instanceof ChannelTitle) {
                return Intrinsics.areEqual(this.text, ((ChannelTitle) other).text);
            }
            int i3 = ColorUtils + 99;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        public final ChannelTitle copy(String text) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(text, "");
            ChannelTitle channelTitle = new ChannelTitle(text);
            int i2 = IsEnabledMessageCompanion + 61;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return channelTitle;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 57;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.text;
            int i4 = i2 + 87;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public static /* synthetic */ ChannelTitle copy$default(ChannelTitle channelTitle, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 45;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                str = channelTitle.text;
            }
            ChannelTitle channelTitleCopy = channelTitle.copy(str);
            int i5 = ColorUtils + 119;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return channelTitleCopy;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelDescription;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "text", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelDescription;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ChannelDescription extends PreferenceCenterDataVO {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChannelDescription(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.text = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.text;
            StringBuilder sb = new StringBuilder("ChannelDescription(text=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 33;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.text;
            if (i3 == 0) {
                return str.hashCode();
            }
            str.hashCode();
            throw null;
        }

        public final String getText() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 67;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.text;
            int i5 = i3 + 79;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChannelDescription)) {
                int i2 = IsEnabledMessageCompanion + 33;
                IsEnabledMessage = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(!Intrinsics.areEqual(this.text, ((ChannelDescription) other).text))) {
                return true;
            }
            int i3 = IsEnabledMessage + 15;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        public final ChannelDescription copy(String text) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(text, "");
            ChannelDescription channelDescription = new ChannelDescription(text);
            int i2 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return channelDescription;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.text;
            if (i3 == 0) {
                int i4 = 23 / 0;
            }
            return str;
        }

        public static /* synthetic */ ChannelDescription copy$default(ChannelDescription channelDescription, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 107;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 121;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    String str2 = channelDescription.text;
                    throw null;
                }
                str = channelDescription.text;
            }
            ChannelDescription channelDescriptionCopy = channelDescription.copy(str);
            int i7 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 26 / 0;
            }
            return channelDescriptionCopy;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\"\u0010\u0006\u001a\u00020\u00058\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b \u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItem;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "text", "id", "", "isEnabled", "analyticsKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItem;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "getId", "Z", "setEnabled", "(Z)V", "getAnalyticsKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ChannelItem extends PreferenceCenterDataVO {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        private final String analyticsKey;
        private final String id;
        private boolean isEnabled;
        private final String text;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ChannelItem(String str, String str2, boolean z, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 8) != 0) {
                int i2 = IsEnabledMessage;
                int i3 = i2 + 81;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 67;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 2 % 2;
                }
                str3 = null;
            }
            this(str, str2, z, str3);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChannelItem(String str, String str2, boolean z, String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.text = str;
            this.id = str2;
            this.isEnabled = z;
            this.analyticsKey = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.text;
            String str2 = this.id;
            boolean z = this.isEnabled;
            String str3 = this.analyticsKey;
            StringBuilder sb = new StringBuilder("ChannelItem(text=");
            sb.append(str);
            sb.append(", id=");
            sb.append(str2);
            sb.append(", isEnabled=");
            sb.append(z);
            sb.append(", analyticsKey=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 19;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO
        public final void setEnabled(boolean z) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 115;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            this.isEnabled = z;
            int i5 = i3 + 117;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        }

        @Override // br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO
        public final boolean isEnabled() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 31;
            ColorUtils = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            boolean z = this.isEnabled;
            int i4 = i2 + 29;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return z;
            }
            throw null;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtils + 39;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                this.text.hashCode();
                this.id.hashCode();
                UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
                throw null;
            }
            int iHashCode = this.text.hashCode();
            int iHashCode2 = this.id.hashCode();
            int iM = UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
            String str = this.analyticsKey;
            if (str == null) {
                i = 0;
            } else {
                int iHashCode3 = str.hashCode();
                int i4 = ColorUtils + 47;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                i = iHashCode3;
            }
            return (((((iHashCode * 31) + iHashCode2) * 31) + iM) * 31) + i;
        }

        public final String getText() {
            int i = 2 % 2;
            int i2 = ColorUtils + 47;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.text;
            int i5 = i3 + 99;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 55 / 0;
            }
            return str;
        }

        public final String getId() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 111;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.id;
            int i5 = i2 + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getAnalyticsKey() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 11;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String str = this.analyticsKey;
            if (i3 == 0) {
                int i4 = 42 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == other) {
                int i4 = i3 + 55;
                ColorUtils = i4 % 128;
                return i4 % 2 != 0;
            }
            if (!(other instanceof ChannelItem)) {
                return false;
            }
            ChannelItem channelItem = (ChannelItem) other;
            if (!Intrinsics.areEqual(this.text, channelItem.text)) {
                int i5 = IsEnabledMessage + 95;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.id, channelItem.id)) {
                return false;
            }
            if (this.isEnabled != channelItem.isEnabled) {
                int i7 = ColorUtils + 57;
                IsEnabledMessage = i7 % 128;
                return i7 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.analyticsKey, channelItem.analyticsKey)) {
                return true;
            }
            int i8 = ColorUtils + 109;
            IsEnabledMessage = i8 % 128;
            return i8 % 2 != 0;
        }

        public final ChannelItem copy(String text, String id, boolean isEnabled, String analyticsKey) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(text, "");
            Intrinsics.checkNotNullParameter(id, "");
            ChannelItem channelItem = new ChannelItem(text, id, isEnabled, analyticsKey);
            int i2 = ColorUtils + 103;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 8 / 0;
            }
            return channelItem;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 19;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.analyticsKey;
            int i4 = i2 + 91;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean component3() {
            int i = 2 % 2;
            int i2 = ColorUtils + 107;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            boolean z = this.isEnabled;
            int i5 = i3 + 119;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return z;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 77;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.id;
            int i4 = i2 + 97;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 97;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.text;
            int i5 = i3 + 73;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ ChannelItem copy$default(ChannelItem channelItem, String str, String str2, boolean z, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtils + 25;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    str = channelItem.text;
                    int i4 = 63 / 0;
                } else {
                    str = channelItem.text;
                }
            }
            if ((i & 2) != 0) {
                int i5 = ColorUtils;
                int i6 = i5 + 77;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    String str4 = channelItem.id;
                    throw null;
                }
                String str5 = channelItem.id;
                int i7 = i5 + 31;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                str2 = str5;
            }
            if ((i & 4) != 0) {
                z = channelItem.isEnabled;
            }
            if ((i & 8) != 0) {
                int i9 = IsEnabledMessage + 73;
                int i10 = i9 % 128;
                ColorUtils = i10;
                int i11 = i9 % 2;
                str3 = channelItem.analyticsKey;
                int i12 = i10 + 21;
                IsEnabledMessage = i12 % 128;
                if (i12 % 2 != 0) {
                    int i13 = 3 / 3;
                }
            }
            ChannelItem channelItemCopy = channelItem.copy(str, str2, z, str3);
            int i14 = ColorUtils + 93;
            IsEnabledMessage = i14 % 128;
            if (i14 % 2 != 0) {
                int i15 = 4 / 0;
            }
            return channelItemCopy;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJF\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\"\u0010\u0007\u001a\u00020\u00068\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b\u0007\u0010\u0010\"\u0004\b!\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b#\u0010\f"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItemSingleChannel;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "title", "description", "id", "", "isEnabled", "analyticsKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItemSingleChannel;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getId", "Z", "setEnabled", "(Z)V", "getAnalyticsKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ChannelItemSingleChannel extends PreferenceCenterDataVO {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        private final String analyticsKey;
        private final String description;
        private final String id;
        private boolean isEnabled;
        private final String title;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ChannelItemSingleChannel(String str, String str2, String str3, boolean z, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str5;
            String str6;
            if ((i & 2) != 0) {
                int i2 = IsEnabledMessage + 75;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 7;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 % 2;
                }
                str5 = null;
            } else {
                str5 = str2;
            }
            if ((i & 16) != 0) {
                int i7 = IsEnabledMessage + 79;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 2 % 2;
                }
                str6 = null;
            } else {
                str6 = str4;
            }
            this(str, str5, str3, z, str6);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChannelItemSingleChannel(String str, String str2, String str3, boolean z, String str4) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.title = str;
            this.description = str2;
            this.id = str3;
            this.isEnabled = z;
            this.analyticsKey = str4;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.description;
            String str3 = this.id;
            boolean z = this.isEnabled;
            String str4 = this.analyticsKey;
            StringBuilder sb = new StringBuilder("ChannelItemSingleChannel(title=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", id=");
            sb.append(str3);
            sb.append(", isEnabled=");
            sb.append(z);
            sb.append(", analyticsKey=");
            sb.append(str4);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 83;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        @Override // br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO
        public final void setEnabled(boolean z) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            this.isEnabled = z;
            if (i3 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO
        public final boolean isEnabled() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 21;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.isEnabled;
            int i5 = i2 + 1;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 27;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode2 = this.title.hashCode();
            String str = this.description;
            if (str == null) {
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
                int i4 = IsEnabledMessage + 85;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
            int iHashCode3 = this.id.hashCode();
            int iM = UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
            String str2 = this.analyticsKey;
            int iHashCode4 = (((((((iHashCode2 * 31) + iHashCode) * 31) + iHashCode3) * 31) + iM) * 31) + (str2 != null ? str2.hashCode() : 0);
            int i6 = ColorUtils + 3;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 32 / 0;
            }
            return iHashCode4;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 21;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.title;
            }
            throw null;
        }

        public final String getId() {
            int i = 2 % 2;
            int i2 = ColorUtils + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.id;
            if (i3 != 0) {
                int i4 = 74 / 0;
            }
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 29;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getAnalyticsKey() {
            int i = 2 % 2;
            int i2 = ColorUtils + 7;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.analyticsKey;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChannelItemSingleChannel)) {
                int i2 = ColorUtils + 17;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            ChannelItemSingleChannel channelItemSingleChannel = (ChannelItemSingleChannel) other;
            if (!Intrinsics.areEqual(this.title, channelItemSingleChannel.title)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.description, channelItemSingleChannel.description)) {
                int i4 = IsEnabledMessage + 97;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.id, channelItemSingleChannel.id)) {
                int i6 = IsEnabledMessage + 61;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (this.isEnabled != channelItemSingleChannel.isEnabled) {
                return false;
            }
            if (!(!Intrinsics.areEqual(this.analyticsKey, channelItemSingleChannel.analyticsKey))) {
                return true;
            }
            int i8 = IsEnabledMessage + 41;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        public final ChannelItemSingleChannel copy(String title, String description, String id, boolean isEnabled, String analyticsKey) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(id, "");
            ChannelItemSingleChannel channelItemSingleChannel = new ChannelItemSingleChannel(title, description, id, isEnabled, analyticsKey);
            int i2 = IsEnabledMessage + 69;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return channelItemSingleChannel;
        }

        public final String component5() {
            int i = 2 % 2;
            int i2 = ColorUtils + 69;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.analyticsKey;
            }
            throw null;
        }

        public final boolean component4() {
            int i = 2 % 2;
            int i2 = ColorUtils + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            boolean z = this.isEnabled;
            if (i3 != 0) {
                int i4 = 86 / 0;
            }
            return z;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.id;
            int i4 = i3 + 49;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 113;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String str = this.description;
            if (i3 == 0) {
                int i4 = 56 / 0;
            }
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 117;
            IsEnabledMessage = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.title;
            int i4 = i2 + 119;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ ChannelItemSingleChannel copy$default(ChannelItemSingleChannel channelItemSingleChannel, String str, String str2, String str3, boolean z, String str4, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = channelItemSingleChannel.title;
            }
            String str5 = str;
            if ((i & 2) != 0) {
                int i3 = ColorUtils;
                int i4 = i3 + 13;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    String str6 = channelItemSingleChannel.description;
                    throw null;
                }
                str2 = channelItemSingleChannel.description;
                int i5 = i3 + 119;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
            String str7 = str2;
            if ((i & 4) != 0) {
                str3 = channelItemSingleChannel.id;
            }
            String str8 = str3;
            if ((i & 8) != 0) {
                z = channelItemSingleChannel.isEnabled;
                int i7 = IsEnabledMessage + 43;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            }
            boolean z2 = z;
            if ((i & 16) != 0) {
                int i9 = ColorUtils + 15;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                str4 = channelItemSingleChannel.analyticsKey;
                if (i10 != 0) {
                    int i11 = 6 / 0;
                }
            }
            ChannelItemSingleChannel channelItemSingleChannelCopy = channelItemSingleChannel.copy(str5, str7, str8, z2, str4);
            int i12 = IsEnabledMessage + 109;
            ColorUtils = i12 % 128;
            if (i12 % 2 != 0) {
                return channelItemSingleChannelCopy;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\"\u0010\u0005\u001a\u00020\u00048\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u0005\u0010\f\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001d\u0010\n"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItemInvisible;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "id", "", "isEnabled", "analyticsKey", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "copy", "(Ljava/lang/String;ZLjava/lang/String;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$ChannelItemInvisible;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Z", "setEnabled", "(Z)V", "getAnalyticsKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ChannelItemInvisible extends PreferenceCenterDataVO {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final String analyticsKey;
        private final String id;
        private boolean isEnabled;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ChannelItemInvisible(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 4) != 0) {
                int i2 = ColorUtils;
                int i3 = i2 + 9;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 41;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
                str2 = null;
            }
            this(str, z, str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChannelItemInvisible(String str, boolean z, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.id = str;
            this.isEnabled = z;
            this.analyticsKey = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.id;
            boolean z = this.isEnabled;
            String str2 = this.analyticsKey;
            StringBuilder sb = new StringBuilder("ChannelItemInvisible(id=");
            sb.append(str);
            sb.append(", isEnabled=");
            sb.append(z);
            sb.append(", analyticsKey=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 17;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        @Override // br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO
        public final void setEnabled(boolean z) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 43;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            this.isEnabled = z;
            int i5 = i2 + 125;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 44 / 0;
            }
        }

        @Override // br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO
        public final boolean isEnabled() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 45;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.isEnabled;
            int i5 = i2 + 99;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 55;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode2 = this.id.hashCode();
            int iM = UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
            String str = this.analyticsKey;
            if (str == null) {
                int i4 = ColorUtils + 25;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            int i6 = (((iHashCode2 * 31) + iM) * 31) + iHashCode;
            int i7 = IsEnabledMessage + 19;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                return i6;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getId() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 13;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.id;
            int i5 = i3 + 23;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 88 / 0;
            }
            return str;
        }

        public final String getAnalyticsKey() {
            int i = 2 % 2;
            int i2 = ColorUtils + 9;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.analyticsKey;
            int i5 = i3 + 23;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChannelItemInvisible)) {
                int i2 = ColorUtils + 53;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            ChannelItemInvisible channelItemInvisible = (ChannelItemInvisible) other;
            if (!Intrinsics.areEqual(this.id, channelItemInvisible.id)) {
                int i4 = ColorUtils + 3;
                IsEnabledMessage = i4 % 128;
                return i4 % 2 == 0;
            }
            if (this.isEnabled != channelItemInvisible.isEnabled || !Intrinsics.areEqual(this.analyticsKey, channelItemInvisible.analyticsKey)) {
                return false;
            }
            int i5 = ColorUtils + 49;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 97 / 0;
            }
            return true;
        }

        public final ChannelItemInvisible copy(String id, boolean isEnabled, String analyticsKey) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(id, "");
            ChannelItemInvisible channelItemInvisible = new ChannelItemInvisible(id, isEnabled, analyticsKey);
            int i2 = IsEnabledMessage + 67;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return channelItemInvisible;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = ColorUtils + 17;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.analyticsKey;
            if (i3 == 0) {
                int i4 = 96 / 0;
            }
            return str;
        }

        public final boolean component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 101;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.isEnabled;
            int i5 = i2 + 113;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 81;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.id;
            int i5 = i3 + 1;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ ChannelItemInvisible copy$default(ChannelItemInvisible channelItemInvisible, String str, boolean z, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 21;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 19;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                str = channelItemInvisible.id;
            }
            if ((i & 2) != 0) {
                z = channelItemInvisible.isEnabled;
            }
            if ((i & 4) != 0) {
                int i8 = ColorUtils + 119;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                str2 = channelItemInvisible.analyticsKey;
            }
            return channelItemInvisible.copy(str, z, str2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$PreferenceCenterDialogCard;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "title", "description", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$PreferenceCenterDialogCard;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PreferenceCenterDialogCard extends PreferenceCenterDataVO {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final String description;
        private final String icon;
        private final String title;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ PreferenceCenterDialogCard(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = IsEnabledMessage + 109;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
                str = null;
            }
            str2 = (i & 2) != 0 ? null : str2;
            if ((i & 4) != 0) {
                int i5 = IsEnabledMessage + 5;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 5 % 5;
                } else {
                    int i7 = 2 % 2;
                }
                str3 = null;
            }
            this(str, str2, str3);
        }

        public PreferenceCenterDialogCard(String str, String str2, String str3) {
            super(null);
            this.title = str;
            this.description = str2;
            this.icon = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.description;
            String str3 = this.icon;
            StringBuilder sb = new StringBuilder("PreferenceCenterDialogCard(title=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", icon=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 117;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 7 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int iHashCode2;
            int i = 2 % 2;
            String str = this.title;
            int iHashCode3 = 0;
            if (str == null) {
                int i2 = IsEnabledMessage + 87;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            String str2 = this.description;
            if (str2 == null) {
                int i4 = FlutterError + 91;
                int i5 = i4 % 128;
                IsEnabledMessage = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 21;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                iHashCode2 = 0;
            } else {
                iHashCode2 = str2.hashCode();
            }
            String str3 = this.icon;
            if (str3 != null) {
                int i9 = IsEnabledMessage + 93;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                iHashCode3 = str3.hashCode();
            }
            return (((iHashCode * 31) + iHashCode2) * 31) + iHashCode3;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 55;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.title;
            int i4 = i2 + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 47;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.icon;
            int i5 = i2 + 25;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 29;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 99;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreferenceCenterDialogCard)) {
                int i2 = FlutterError + 79;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            PreferenceCenterDialogCard preferenceCenterDialogCard = (PreferenceCenterDialogCard) other;
            if (!Intrinsics.areEqual(this.title, preferenceCenterDialogCard.title)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.description, preferenceCenterDialogCard.description)) {
                int i4 = FlutterError + 85;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.icon, preferenceCenterDialogCard.icon)) {
                int i6 = FlutterError + 55;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            int i8 = IsEnabledMessage + 7;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        public final PreferenceCenterDialogCard copy(String title, String description, String icon) {
            int i = 2 % 2;
            PreferenceCenterDialogCard preferenceCenterDialogCard = new PreferenceCenterDialogCard(title, description, icon);
            int i2 = IsEnabledMessage + 93;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return preferenceCenterDialogCard;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 83;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.icon;
            if (i3 != 0) {
                int i4 = 44 / 0;
            }
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 111;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 55;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 79;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 47;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 76 / 0;
            }
            return str;
        }

        public static /* synthetic */ PreferenceCenterDialogCard copy$default(PreferenceCenterDialogCard preferenceCenterDialogCard, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 39;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
                str = preferenceCenterDialogCard.title;
            }
            if ((i & 2) != 0) {
                int i5 = i3 + 21;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                str2 = preferenceCenterDialogCard.description;
                if (i6 != 0) {
                    int i7 = 23 / 0;
                }
            }
            if ((i & 4) != 0) {
                str3 = preferenceCenterDialogCard.icon;
            }
            return preferenceCenterDialogCard.copy(str, str2, str3);
        }

        public PreferenceCenterDialogCard() {
            this(null, null, null, 7, null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$PreferenceCenterLinkText;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "title", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO$PreferenceCenterLinkText;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PreferenceCenterLinkText extends PreferenceCenterDataVO {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final String action;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PreferenceCenterLinkText(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.title = str;
            this.action = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.action;
            StringBuilder sb = new StringBuilder("PreferenceCenterLinkText(title=");
            sb.append(str);
            sb.append(", action=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 125;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.title.hashCode() * 31) + this.action.hashCode();
            int i4 = ColorUtilsCompanion + 79;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 64 / 0;
            }
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 55;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.title;
            int i4 = i2 + 51;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final String getAction() {
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.action;
            int i5 = i3 + 13;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
        
            if ((r6 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText) != false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
        
            r3 = r3 + 77;
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText.FlutterError = r3 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        
            if ((r3 % 2) != 0) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        
            r6 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
        
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title)) == true) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.action, r6.action) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        
            r3 = r3 + 71;
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText.FlutterError = r3 % 128;
            r3 = r3 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
        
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
                int r1 = br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText.FlutterError
                r2 = 1
                int r1 = r1 + r2
                int r3 = r1 % 128
                br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText.ColorUtilsCompanion = r3
                int r1 = r1 % r0
                r4 = 0
                if (r1 == 0) goto L15
                r1 = 29
                int r1 = r1 / r4
                if (r5 != r6) goto L1f
                goto L17
            L15:
                if (r5 != r6) goto L1f
            L17:
                int r3 = r3 + 71
                int r6 = r3 % 128
                br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText.FlutterError = r6
                int r3 = r3 % r0
                return r2
            L1f:
                boolean r1 = r6 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText
                if (r1 != 0) goto L2e
                int r3 = r3 + 77
                int r6 = r3 % 128
                br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText.FlutterError = r6
                int r3 = r3 % r0
                if (r3 != 0) goto L2d
                return r2
            L2d:
                return r4
            L2e:
                br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO$PreferenceCenterLinkText r6 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText) r6
                java.lang.String r0 = r5.title
                java.lang.String r1 = r6.title
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                r0 = r0 ^ r2
                if (r0 == r2) goto L46
                java.lang.String r0 = r5.action
                java.lang.String r6 = r6.action
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r6 == 0) goto L46
                return r2
            L46:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText.equals(java.lang.Object):boolean");
        }

        public final PreferenceCenterLinkText copy(String title, String action) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(action, "");
            PreferenceCenterLinkText preferenceCenterLinkText = new PreferenceCenterLinkText(title, action);
            int i2 = FlutterError + 23;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return preferenceCenterLinkText;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 113;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.action;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 33;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 111;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ PreferenceCenterLinkText copy$default(PreferenceCenterLinkText preferenceCenterLinkText, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = FlutterError + 33;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    String str3 = preferenceCenterLinkText.title;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str = preferenceCenterLinkText.title;
            }
            if ((i & 2) != 0) {
                str2 = preferenceCenterLinkText.action;
                int i4 = ColorUtilsCompanion + 45;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
            return preferenceCenterLinkText.copy(str, str2);
        }
    }

    public void setEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.isEnabled = z;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public boolean isEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isEnabled;
        int i5 = i2 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public /* synthetic */ PreferenceCenterDataVO(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
