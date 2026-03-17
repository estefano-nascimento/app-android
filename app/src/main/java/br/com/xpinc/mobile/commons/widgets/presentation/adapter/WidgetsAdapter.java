package br.com.xpinc.mobile.commons.widgets.presentation.adapter;

import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.widgets.domain.model.WidgetVO;
import br.com.xpinc.mobile.commons.widgets.presentation.builder.WidgetBuilder;
import br.com.xpinc.mobile.commons.widgets.presentation.model.WidgetBounds;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0002\u0014\u0015B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00028\u0006@FX\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\bR(\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00020\f8\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010R\"\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00110\f8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\t\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter;", "", "", "Lbr/com/xpinc/mobile/commons/widgets/presentation/builder/WidgetBuilder;", "p0", "<init>", "(Ljava/util/List;)V", "IsEnabledMessageCompanion", "Ljava/util/List;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetVO;", "FlutterError", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter$Item;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "ColorUtils", "", "Companion", "Item"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WidgetsAdapter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private SingleLiveEvent<Integer> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<Item> ColorUtils;
    public List<WidgetVO> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private SingleLiveEvent<List<Item>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<WidgetBuilder> ColorUtilsCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    @Inject
    public WidgetsAdapter(List<? extends WidgetBuilder> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = list;
        this.FlutterError = CollectionsKt.emptyList();
        this.IsEnabledMessageCompanion = new SingleLiveEvent<>();
        this.IsEnabledMessage = new SingleLiveEvent<>();
        this.ColorUtils = new ArrayList();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u0014\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\f\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter$Item;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "IsEnabledMessage", "FlutterError", "I", "Lbr/com/xpinc/mobile/commons/widgets/presentation/builder/WidgetBuilder;", "Lbr/com/xpinc/mobile/commons/widgets/presentation/builder/WidgetBuilder;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/commons/widgets/presentation/builder/WidgetBuilder;", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "()Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Item {
        private static int ColorUtilsCompanion = 0;
        private static int ToggleMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final WidgetBounds ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final WidgetBuilder ColorUtilsCompanion;

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            int i2 = this.IsEnabledMessageCompanion;
            WidgetBuilder widgetBuilder = this.ColorUtilsCompanion;
            WidgetBounds widgetBounds = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Item(IsEnabledMessage=");
            sb.append(str);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(i2);
            sb.append(", ColorUtilsCompanion=");
            sb.append(widgetBuilder);
            sb.append(", ColorUtils=");
            sb.append(widgetBounds);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtilsCompanion + 31;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 7 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 99;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                this.IsEnabledMessage.hashCode();
                this.ColorUtilsCompanion.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode2 = this.IsEnabledMessage.hashCode();
            int i3 = this.IsEnabledMessageCompanion;
            int iHashCode3 = this.ColorUtilsCompanion.hashCode();
            WidgetBounds widgetBounds = this.ColorUtils;
            if (widgetBounds == null) {
                int i4 = ToggleMessageCompanion + 105;
                ColorUtilsCompanion = i4 % 128;
                iHashCode = i4 % 2 != 0 ? 1 : 0;
            } else {
                iHashCode = widgetBounds.hashCode();
            }
            return (((((iHashCode2 * 31) + i3) * 31) + iHashCode3) * 31) + iHashCode;
        }

        public final int FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 33;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 59;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessage;
            int i5 = i2 + 43;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final WidgetBuilder ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final WidgetBounds ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 91;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            WidgetBounds widgetBounds = this.ColorUtils;
            int i5 = i2 + 97;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return widgetBounds;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item) != false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r1 = r1 + 27;
            br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ToggleMessageCompanion = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            if ((r1 % 2) == 0) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            r6 = null;
            r6.hashCode();
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        
            r6 = (br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessage, r6.IsEnabledMessage) != false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
        
            r6 = br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ToggleMessageCompanion + 117;
            br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ColorUtilsCompanion = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
        
            if (r5.IsEnabledMessageCompanion == r6.IsEnabledMessageCompanion) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
        
            r6 = br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ColorUtilsCompanion + 21;
            br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ToggleMessageCompanion = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
        
            if ((r6 % 2) != 0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtilsCompanion, r6.ColorUtilsCompanion) != false) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
        
            r6 = br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ColorUtilsCompanion + 59;
            br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ToggleMessageCompanion = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
        
            if ((r6 % 2) != 0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtils, r6.ColorUtils) != false) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
        
            return true;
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
                int r1 = br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ColorUtilsCompanion
                int r2 = r1 + 13
                int r3 = r2 % 128
                br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ToggleMessageCompanion = r3
                int r2 = r2 % r0
                r3 = 1
                r4 = 0
                if (r2 != 0) goto L16
                r2 = 52
                int r2 = r2 / r4
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r3
            L19:
                boolean r2 = r6 instanceof br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item
                if (r2 != 0) goto L2c
                int r1 = r1 + 27
                int r6 = r1 % 128
                br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ToggleMessageCompanion = r6
                int r1 = r1 % r0
                if (r1 == 0) goto L27
                return r4
            L27:
                r6 = 0
                r6.hashCode()
                throw r6
            L2c:
                br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter$Item r6 = (br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item) r6
                java.lang.String r1 = r5.IsEnabledMessage
                java.lang.String r2 = r6.IsEnabledMessage
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                if (r1 != 0) goto L42
                int r6 = br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ToggleMessageCompanion
                int r6 = r6 + 117
                int r1 = r6 % 128
                br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ColorUtilsCompanion = r1
                int r6 = r6 % r0
                return r4
            L42:
                int r1 = r5.IsEnabledMessageCompanion
                int r2 = r6.IsEnabledMessageCompanion
                if (r1 == r2) goto L55
                int r6 = br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ColorUtilsCompanion
                int r6 = r6 + 21
                int r1 = r6 % 128
                br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ToggleMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 != 0) goto L54
                return r3
            L54:
                return r4
            L55:
                br.com.xpinc.mobile.commons.widgets.presentation.builder.WidgetBuilder r1 = r5.ColorUtilsCompanion
                br.com.xpinc.mobile.commons.widgets.presentation.builder.WidgetBuilder r2 = r6.ColorUtilsCompanion
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                if (r1 != 0) goto L6d
                int r6 = br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ColorUtilsCompanion
                int r6 = r6 + 59
                int r1 = r6 % 128
                br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.ToggleMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 != 0) goto L6b
                goto L6c
            L6b:
                r3 = r4
            L6c:
                return r3
            L6d:
                br.com.xpinc.mobile.commons.widgets.presentation.model.WidgetBounds r0 = r5.ColorUtils
                br.com.xpinc.mobile.commons.widgets.presentation.model.WidgetBounds r6 = r6.ColorUtils
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r6 != 0) goto L78
                return r4
            L78:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter.Item.equals(java.lang.Object):boolean");
        }
    }

    public final SingleLiveEvent<List<Item>> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }

    public final SingleLiveEvent<Integer> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        SingleLiveEvent<Integer> singleLiveEvent = this.IsEnabledMessage;
        int i5 = i3 + 83;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ToggleMessage + 7;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }
}
