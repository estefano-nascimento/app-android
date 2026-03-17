package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.CollectionShortcutsComponentViewKt;
import br.com.xpinc.commons.xpuzzle.components.R;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.CollectionShortcutsOffset;
import br.com.xpinc.commons.xpuzzle.components.model.CollectionShortcutsVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer;
import br.com.xpinc.commons.xpuzzle.view.collectionshortcut.CollectionShortcutsView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJK\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102*\u0010\t\u001a&\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011j\u0004\u0018\u0001`\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionShortcutsRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionShortcutsViewHolder;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionShortcutsViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "IsEnabledMessage", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lkotlin/jvm/functions/Function2;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionShortcutsViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollectionShortcutsRenderer extends ViewRenderer<CollectionShortcutsViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public CollectionShortcutsRenderer() {
        super("CollectionShortcuts");
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CollectionShortcutsViewHolder collectionShortcutsViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup, iAnalytics, function2);
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        int i5 = ColorUtils + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return collectionShortcutsViewHolderIsEnabledMessage;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xPuzzleVO, (CollectionShortcutsViewHolder) viewHolder);
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(CollectionShortcutsView collectionShortcutsView, CollectionShortcutsViewHolder collectionShortcutsViewHolder, XPuzzleVO xPuzzleVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(collectionShortcutsView, "");
        Intrinsics.checkNotNullParameter(collectionShortcutsViewHolder, "");
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        collectionShortcutsView.setCurrentState(StateComponent.State.WakelockPlusApi);
        Function2<String, String, Unit> function2IsEnabledMessage = collectionShortcutsViewHolder.IsEnabledMessage();
        if (function2IsEnabledMessage != null) {
            int i2 = ColorUtils + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String id = xPuzzleVO.getId();
            String path = xPuzzleVO.getPath();
            function2IsEnabledMessage.invoke(id, path != null ? path : "");
            int i4 = ColorUtils + 63;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static CollectionShortcutsViewHolder IsEnabledMessage(ViewGroup p0, IAnalytics p1, Function2<? super String, ? super String, Unit> p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        CollectionShortcutsView collectionShortcutsView = new CollectionShortcutsView(context, null, 0, 0, 14, null);
        collectionShortcutsView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        CollectionShortcutsViewHolder collectionShortcutsViewHolder = new CollectionShortcutsViewHolder(collectionShortcutsView, p1, p2);
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return collectionShortcutsViewHolder;
    }

    private static void IsEnabledMessageCompanion(final XPuzzleVO xPuzzleVO, final CollectionShortcutsViewHolder collectionShortcutsViewHolder) {
        String left;
        int iIntValue;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(collectionShortcutsViewHolder, "");
        final CollectionShortcutsView collectionShortcutsViewColorUtils = collectionShortcutsViewHolder.ColorUtils();
        XPuzzleState.Companion companion = XPuzzleState.INSTANCE;
        XPuzzleState xPuzzleStateIsEnabledMessageCompanion = XPuzzleState.Companion.IsEnabledMessageCompanion(xPuzzleVO.getState());
        CollectionShortcutsComponentViewKt.IsEnabledMessageCompanion(collectionShortcutsViewColorUtils, xPuzzleVO.getStyle());
        collectionShortcutsViewColorUtils.setCurrentState(XPuzzleStateKt.FlutterError(xPuzzleStateIsEnabledMessageCompanion));
        int i4 = WhenMappings.$EnumSwitchMapping$0[xPuzzleStateIsEnabledMessageCompanion.ordinal()];
        boolean z = true;
        if (i4 != 1 && i4 != 2) {
            int i5 = ColorUtils + 71;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (i4 != 3) {
                collectionShortcutsViewColorUtils.setErrorMessageResource(R.string.ColorUtilsCompanion);
                collectionShortcutsViewColorUtils.setOnItemClicked(null);
                collectionShortcutsViewColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.CollectionShortcutsRenderer$$ExternalSyntheticLambda0
                    private static int ColorUtils = 0;
                    private static int FlutterError = 1;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = 2 % 2;
                        int i8 = FlutterError + 19;
                        ColorUtils = i8 % 128;
                        int i9 = i8 % 2;
                        CollectionShortcutsView collectionShortcutsView = collectionShortcutsViewColorUtils;
                        if (i9 == 0) {
                            CollectionShortcutsRenderer.ColorUtilsCompanion(collectionShortcutsView, collectionShortcutsViewHolder, xPuzzleVO, view);
                            return;
                        }
                        CollectionShortcutsRenderer.ColorUtilsCompanion(collectionShortcutsView, collectionShortcutsViewHolder, xPuzzleVO, view);
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                });
                return;
            }
            collectionShortcutsViewColorUtils.setOnClickListener(null);
            collectionShortcutsViewColorUtils.setOnItemClicked(null);
            Function2<String, String, Unit> function2IsEnabledMessage = collectionShortcutsViewHolder.IsEnabledMessage();
            if (function2IsEnabledMessage != null) {
                int i7 = IsEnabledMessageCompanion + 93;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                String id = xPuzzleVO.getId();
                String path = xPuzzleVO.getPath();
                if (path != null) {
                    int i9 = IsEnabledMessageCompanion + 35;
                    ColorUtils = i9 % 128;
                    if (i9 % 2 != 0) {
                        throw null;
                    }
                    str = path;
                }
                function2IsEnabledMessage.invoke(id, str);
                return;
            }
            return;
        }
        Object objConvertValue = new ObjectMapper().convertValue(xPuzzleVO.getData(), (Class<Object>) CollectionShortcutsVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.CollectionShortcutsVO");
        }
        CollectionShortcutsVO collectionShortcutsVO = (CollectionShortcutsVO) objConvertValue;
        Context context = collectionShortcutsViewColorUtils.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        CollectionShortcutsOffset offset = collectionShortcutsVO.getOffset();
        if (offset != null) {
            int i10 = ColorUtils + 87;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                offset.getLeft();
                throw null;
            }
            left = offset.getLeft();
        } else {
            left = null;
        }
        if (left == null) {
            int i11 = ColorUtils + 105;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 86 / 0;
            }
            left = "";
        }
        Integer numIsEnabledMessage = ContextExtKt.IsEnabledMessage(context, left);
        if (numIsEnabledMessage != null && numIsEnabledMessage.intValue() == 0) {
            int i13 = ColorUtils + 15;
            IsEnabledMessageCompanion = i13 % 128;
            if (i13 % 2 == 0) {
                throw null;
            }
            numIsEnabledMessage = null;
        }
        if (numIsEnabledMessage != null) {
            int i14 = IsEnabledMessageCompanion + 103;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            iIntValue = Integer.valueOf(collectionShortcutsViewColorUtils.getContext().getResources().getDimensionPixelSize(numIsEnabledMessage.intValue())).intValue();
        } else {
            iIntValue = 0;
        }
        collectionShortcutsViewColorUtils.setItemsStartOffset(iIntValue);
        Context context2 = collectionShortcutsViewColorUtils.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        CollectionShortcutsOffset offset2 = collectionShortcutsVO.getOffset();
        String right = offset2 != null ? offset2.getRight() : null;
        if (right != null) {
            int i16 = ColorUtils + 111;
            IsEnabledMessageCompanion = i16 % 128;
            if (i16 % 2 == 0) {
                throw null;
            }
            str = right;
        }
        Integer numIsEnabledMessage2 = ContextExtKt.IsEnabledMessage(context2, str);
        if (numIsEnabledMessage2 != null) {
            if (numIsEnabledMessage2.intValue() != 0) {
                int i17 = ColorUtils + 5;
                IsEnabledMessageCompanion = i17 % 128;
                int i18 = i17 % 2;
            } else {
                z = false;
            }
        }
        Integer num = z ? numIsEnabledMessage2 : null;
        collectionShortcutsViewColorUtils.setItemsEndOffset(num != null ? Integer.valueOf(collectionShortcutsViewColorUtils.getContext().getResources().getDimensionPixelSize(num.intValue())).intValue() : 0);
        CollectionShortcutsComponentViewKt.ColorUtilsCompanion(collectionShortcutsViewColorUtils, collectionShortcutsVO, collectionShortcutsViewHolder.ColorUtilsCompanion());
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[XPuzzleState.values().length];
            try {
                iArr[XPuzzleState.SUCCESS.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 95;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XPuzzleState.STATIC.ordinal()] = 2;
                int i3 = IsEnabledMessageCompanion + 25;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[XPuzzleState.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i5 = IsEnabledMessageCompanion + 61;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }
    }

    private static /* synthetic */ void ColorUtils(CollectionShortcutsView collectionShortcutsView, CollectionShortcutsViewHolder collectionShortcutsViewHolder, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(collectionShortcutsView, collectionShortcutsViewHolder, xPuzzleVO);
            Callback.onClick_exit();
            int i4 = ColorUtils + 123;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(CollectionShortcutsView collectionShortcutsView, CollectionShortcutsViewHolder collectionShortcutsViewHolder, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(collectionShortcutsView, collectionShortcutsViewHolder, xPuzzleVO, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
