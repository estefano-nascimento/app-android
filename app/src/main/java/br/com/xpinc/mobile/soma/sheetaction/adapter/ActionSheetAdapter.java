package br.com.xpinc.mobile.soma.sheetaction.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.sheetaction.ActionView;
import br.com.xpinc.mobile.soma.sheetaction.ActionViewData;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0019\u001aJ\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R(\u0010\u0017\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/adapter/ActionSheetAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "p0", "", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemViewType", "(I)I", "", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionView$ActionViewVO;", "FlutterError", "Ljava/util/List;", "ColorUtilsCompanion", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "ActionSheetViewHolder", "StyleType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActionSheetAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private Function1<? super ActionViewData<?>, Unit> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<ActionView.ActionViewVO<?>> ColorUtilsCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ActionView actionView = new ActionView(context, null, 0, 6, null);
        actionView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        StyleType.Companion companion = StyleType.INSTANCE;
        ActionSheetViewHolder actionSheetViewHolder = new ActionSheetViewHolder(actionView, StyleType.Companion.FlutterError(p1));
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return actionSheetViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.size();
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!(p0 instanceof ActionSheetViewHolder))) {
            int i4 = IsEnabledMessageCompanion + 43;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            ((ActionSheetViewHolder) p0).FlutterError(this.ColorUtilsCompanion.get(p1), this.ColorUtils);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int getItemViewType(int r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            java.util.List<br.com.xpinc.mobile.soma.sheetaction.ActionView$ActionViewVO<?>> r1 = r4.ColorUtilsCompanion
            int r1 = r1.size()
            r2 = 1
            if (r1 != r2) goto L29
            int r5 = br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.ColorUtilsCompanion
            int r5 = r5 + 51
            int r1 = r5 % 128
            br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.IsEnabledMessageCompanion = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L22
            br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter$StyleType r5 = br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.StyleType.FlutterError
            int r5 = r5.ColorUtils()
            r1 = 30
            int r1 = r1 / 0
            goto L75
        L22:
            br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter$StyleType r5 = br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.StyleType.FlutterError
            int r5 = r5.ColorUtils()
            goto L75
        L29:
            java.util.List<br.com.xpinc.mobile.soma.sheetaction.ActionView$ActionViewVO<?>> r1 = r4.ColorUtilsCompanion
            int r1 = r1.size()
            if (r1 != r0) goto L43
            int r1 = br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.ColorUtilsCompanion
            int r1 = r1 + 125
            int r3 = r1 % 128
            br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            if (r5 != r2) goto L43
            br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter$StyleType r5 = br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.StyleType.IsEnabledMessage
            int r5 = r5.ColorUtils()
            goto L75
        L43:
            if (r5 != 0) goto L4c
            br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter$StyleType r5 = br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.StyleType.ColorUtils
            int r5 = r5.ColorUtils()
            goto L75
        L4c:
            int r1 = r4.getItemCount()
            int r1 = r1 - r2
            if (r5 != r1) goto L6f
            int r5 = br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.ColorUtilsCompanion
            int r5 = r5 + 17
            int r1 = r5 % 128
            br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.IsEnabledMessageCompanion = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L65
            br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter$StyleType r5 = br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.StyleType.ColorUtilsCompanion
            int r5 = r5.ColorUtils()
            goto L75
        L65:
            br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter$StyleType r5 = br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.StyleType.ColorUtilsCompanion
            r5.ColorUtils()
            r5 = 0
            r5.hashCode()
            throw r5
        L6f:
            br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter$StyleType r5 = br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.StyleType.IsEnabledMessageCompanion
            int r5 = r5.ColorUtils()
        L75:
            int r1 = br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.IsEnabledMessageCompanion
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetAdapter.getItemViewType(int):int");
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\f\u001a\u00020\u000b2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\b2\u0018\u0010\u0005\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/adapter/ActionSheetAdapter$ActionSheetViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionView;", "p0", "Lbr/com/xpinc/mobile/soma/sheetaction/adapter/ActionSheetAdapter$StyleType;", "p1", "<init>", "(Lbr/com/xpinc/mobile/soma/sheetaction/ActionView;Lbr/com/xpinc/mobile/soma/sheetaction/adapter/ActionSheetAdapter$StyleType;)V", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionView$ActionViewVO;", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "", "FlutterError", "(Lbr/com/xpinc/mobile/soma/sheetaction/ActionView$ActionViewVO;Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionView;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/soma/sheetaction/adapter/ActionSheetAdapter$StyleType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ActionSheetViewHolder extends RecyclerView.ViewHolder {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final ActionView FlutterError;
        private final StyleType ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActionSheetViewHolder(ActionView actionView, StyleType styleType) {
            super(actionView);
            Intrinsics.checkNotNullParameter(actionView, "");
            Intrinsics.checkNotNullParameter(styleType, "");
            this.FlutterError = actionView;
            this.ColorUtilsCompanion = styleType;
        }

        public final void FlutterError(ActionView.ActionViewVO<?> p0, Function1<? super ActionViewData<?>, Unit> p1) {
            ActionView actionViewIsEnabledMessage;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.ColorUtilsCompanion.ordinal()];
            if (i2 == 1) {
                ActionView actionViewIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
                int i3 = IsEnabledMessageCompanion + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                actionViewIsEnabledMessage = actionViewIsEnabledMessageCompanion;
            } else if (i2 != 2) {
                int i5 = IsEnabledMessage;
                int i6 = i5 + 59;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0 ? i2 == 3 : i2 == 5) {
                    actionViewIsEnabledMessage = this.FlutterError.ColorUtils();
                } else {
                    int i7 = i5 + 85;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    if (i2 != 4) {
                        int i9 = i5 + 23;
                        IsEnabledMessageCompanion = i9 % 128;
                        int i10 = i9 % 2;
                        if (i2 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        actionViewIsEnabledMessage = (ActionView) ActionView.ColorUtils(Kangaroo.FlutterError(), 1384000351, new Object[]{this.FlutterError}, Kangaroo.FlutterError(), -1384000351, Kangaroo.FlutterError(), Kangaroo.FlutterError());
                    } else {
                        actionViewIsEnabledMessage = this.FlutterError.FlutterError();
                    }
                }
            } else {
                actionViewIsEnabledMessage = this.FlutterError.IsEnabledMessage();
            }
            actionViewIsEnabledMessage.ColorUtils(p0);
            if (p1 != null) {
                this.FlutterError.setOnActionClickListener(p1);
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            static {
                int[] iArr = new int[StyleType.values().length];
                try {
                    iArr[StyleType.FlutterError.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StyleType.ColorUtils.ordinal()] = 2;
                    int i = ColorUtilsCompanion + 109;
                    IsEnabledMessageCompanion = i % 128;
                    int i2 = i % 2;
                    int i3 = 2 % 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StyleType.IsEnabledMessageCompanion.ordinal()] = 3;
                    int i4 = IsEnabledMessageCompanion + 39;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    int i6 = 2 % 2;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StyleType.ColorUtilsCompanion.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StyleType.IsEnabledMessage.ordinal()] = 5;
                    int i7 = 2 % 2;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\bj\u0002\b\rj\u0002\b\u000ej\u0002\b\n"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/adapter/ActionSheetAdapter$StyleType;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "ToggleMessageCompanion", "I", "ColorUtils", "()I", "IsEnabledMessage", "Companion", "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StyleType {
        private static int ArtificialStackFrames = 1;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static final /* synthetic */ StyleType[] Messages_gKt;
        private static int ToggleMessage = 0;
        private static final /* synthetic */ EnumEntries WakelockPlusApi;
        private static int WakelockPlusApiCompanion = 1;
        private static int WakelockPlusApiCompanioncodec2;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private final int IsEnabledMessage;
        public static final StyleType FlutterError = new StyleType("SINGLE", 0, 0);
        public static final StyleType ColorUtils = new StyleType("TOP", 1, 1);
        public static final StyleType IsEnabledMessageCompanion = new StyleType("MIDDLE", 2, 2);
        public static final StyleType ColorUtilsCompanion = new StyleType("BOTTOM", 3, 3);
        public static final StyleType IsEnabledMessage = new StyleType("BOTTOM_MARGIN_TOP", 4, 4);

        private StyleType(String str, int i, int i2) {
            this.IsEnabledMessage = i2;
        }

        static {
            StyleType[] styleTypeArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            Messages_gKt = styleTypeArrIsEnabledMessageCompanion;
            WakelockPlusApi = EnumEntriesKt.enumEntries(styleTypeArrIsEnabledMessageCompanion);
            DefaultConstructorMarker defaultConstructorMarker = null;
            INSTANCE = new Companion(defaultConstructorMarker);
            int i = ArtificialStackFrames + 3;
            WakelockPlusApiCompanioncodec2 = i % 128;
            if (i % 2 == 0) {
                return;
            }
            defaultConstructorMarker.hashCode();
            throw null;
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/adapter/ActionSheetAdapter$StyleType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/mobile/soma/sheetaction/adapter/ActionSheetAdapter$StyleType;", "FlutterError", "(I)Lbr/com/xpinc/mobile/soma/sheetaction/adapter/ActionSheetAdapter$StyleType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            private Companion() {
            }

            public static StyleType FlutterError(int p0) {
                StyleType styleType;
                int i = 2 % 2;
                StyleType[] styleTypeArrValues = StyleType.values();
                int length = styleTypeArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        int i3 = IsEnabledMessageCompanion + 15;
                        ColorUtils = i3 % 128;
                        int i4 = i3 % 2;
                        styleType = null;
                        break;
                    }
                    styleType = styleTypeArrValues[i2];
                    if (styleType.ColorUtils() == p0) {
                        break;
                    }
                    int i5 = IsEnabledMessageCompanion + 113;
                    ColorUtils = i5 % 128;
                    i2 = i5 % 2 == 0 ? i2 + 127 : i2 + 1;
                }
                return styleType == null ? StyleType.FlutterError : styleType;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static StyleType valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessage + 37;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            StyleType styleType = (StyleType) Enum.valueOf(StyleType.class, str);
            int i4 = ToggleMessage + 41;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return styleType;
        }

        public static StyleType[] values() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 25;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            StyleType[] styleTypeArr = (StyleType[]) Messages_gKt.clone();
            int i4 = WakelockPlusApiCompanion + 119;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return styleTypeArr;
        }

        public final int ColorUtils() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 81;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.IsEnabledMessage;
            }
            throw null;
        }

        private static final /* synthetic */ StyleType[] IsEnabledMessageCompanion() {
            StyleType[] styleTypeArr;
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion;
            int i3 = i2 + 83;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                styleTypeArr = new StyleType[2];
                styleTypeArr[0] = FlutterError;
                styleTypeArr[1] = ColorUtils;
                styleTypeArr[4] = IsEnabledMessageCompanion;
                styleTypeArr[5] = ColorUtilsCompanion;
                styleTypeArr[5] = IsEnabledMessage;
            } else {
                styleTypeArr = new StyleType[]{FlutterError, ColorUtils, IsEnabledMessageCompanion, ColorUtilsCompanion, IsEnabledMessage};
            }
            int i4 = i2 + 27;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return styleTypeArr;
        }
    }
}
