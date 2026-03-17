package br.com.xp.selectionfilter;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.OptionFilterVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.dynamic.presentation.adapter.Dynamic;
import br.com.xp.dynamic.presentation.adapter.DynamicAdapter;
import br.com.xp.dynamic.presentation.adapter.renderers.OptionsFilterRenderer;
import br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.xpinc.soma.buttons.SomaLoadingButton;
import dagger.android.support.DaggerDialogFragment;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 -2\u00020\u0001:\u0001-B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00132\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\b\u0002\u0010\t\u001a\u00020\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010 \u001a\u00020\u001b8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u0019\u0010\u001fR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010$R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010)R$\u0010,\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u0010\u0018\u00010*8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010+R$\u0010&\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u0010\u0018\u00010*8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010+"}, d2 = {"Lbr/com/xp/selectionfilter/SelectionView;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "", "", "p3", "FlutterError", "(Landroidx/fragment/app/FragmentManager;Ljava/util/List;ILjava/lang/String;)V", "Lbr/com/xp/dynamic/presentation/adapter/DynamicAdapter;", "ColorUtils", "Lbr/com/xp/dynamic/presentation/adapter/DynamicAdapter;", "()Lbr/com/xp/dynamic/presentation/adapter/DynamicAdapter;", "(Lbr/com/xp/dynamic/presentation/adapter/DynamicAdapter;)V", "IsEnabledMessageCompanion", "Ljava/util/List;", "ColorUtilsCompanion", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "IsEnabledMessage", "WakelockPlusApiCompanion", "I", "ToggleMessageCompanion", "Ljava/lang/String;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "Messages_gKt", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectionView extends DaggerDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public DynamicAdapter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private OptionFilterVO IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Function1<? super OptionFilterVO, Unit> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Function1<? super OptionFilterVO, Unit> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public List<? extends SimpleVO> ColorUtilsCompanion = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private String ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int FlutterError;

    @Inject
    public SelectionView() {
    }

    public static final /* synthetic */ Function1 access$getOnItemTChosen$p(SelectionView selectionView) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 25;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Function1<? super OptionFilterVO, Unit> function1 = selectionView.WakelockPlusApiCompanion;
        if (i4 != 0) {
            int i5 = 96 / 0;
        }
        int i6 = i2 + 11;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void access$setActualOptionFilterVO$p(SelectionView selectionView, OptionFilterVO optionFilterVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        selectionView.IsEnabledMessage = optionFilterVO;
        if (i3 != 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void access$setSelectedPosition$p(SelectionView selectionView, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage;
        int i4 = i3 + 107;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        selectionView.FlutterError = i;
        if (i5 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i6 = i3 + 71;
        Messages_gKt = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 38 / 0;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/selectionfilter/SelectionView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private DynamicAdapter ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 11;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        DynamicAdapter dynamicAdapter = this.IsEnabledMessageCompanion;
        if (dynamicAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 107;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return dynamicAdapter;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return p0.inflate(R.layout.ColorUtils, p1);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        p0.inflate(R.layout.ColorUtils, p1);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i;
        int i2 = 2 % 2;
        Context contextRequireContext = requireContext();
        Context context = getContext();
        if (context != null) {
            i = ContextExtensionKt.ColorUtils(context, R.attr.ColorUtils).resourceId;
            int i3 = Messages_gKt + 113;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        } else {
            i = R.style.FlutterError;
        }
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(contextRequireContext, i);
        int i5 = ToggleMessage + 27;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return bottomSheetDialog;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(SelectionView selectionView, SomaLoadingButton somaLoadingButton) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(selectionView, "");
        Intrinsics.checkNotNullParameter(somaLoadingButton, "");
        OptionFilterVO optionFilterVO = selectionView.IsEnabledMessage;
        if (optionFilterVO != null) {
            int i2 = Messages_gKt + 11;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                ViewRenderer<RecyclerView.ViewHolder> renderer = selectionView.ColorUtils().getRenderer(DynamicComponent.OPTIONFILTER.getType());
                Intrinsics.checkNotNull(renderer, "");
                ((OptionsFilterRenderer) renderer).setSelectedPosition(selectionView.FlutterError);
                Function1<? super OptionFilterVO, Unit> function1 = selectionView.Messages_gKt;
                throw null;
            }
            ViewRenderer<RecyclerView.ViewHolder> renderer2 = selectionView.ColorUtils().getRenderer(DynamicComponent.OPTIONFILTER.getType());
            Intrinsics.checkNotNull(renderer2, "");
            ((OptionsFilterRenderer) renderer2).setSelectedPosition(selectionView.FlutterError);
            Function1<? super OptionFilterVO, Unit> function12 = selectionView.Messages_gKt;
            if (function12 != null) {
                function12.invoke(optionFilterVO);
            }
            somaLoadingButton.setLoading(true);
        }
        int i3 = ToggleMessage + 69;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 28 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        View viewFindViewById = p0.findViewById(R.id.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = p0.findViewById(R.id.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "");
        final SomaLoadingButton somaLoadingButton = (SomaLoadingButton) viewFindViewById2;
        View viewFindViewById3 = p0.findViewById(R.id.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "");
        TextView textView = (TextView) viewFindViewById3;
        Context context = getContext();
        if (context != null) {
            FlutterError(new DynamicAdapter());
            recyclerView.setAdapter(ColorUtils());
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            ColorUtils().registerRenderer(new OptionsFilterRenderer(new OptionsFilterRenderer.OptionSelectedListener() { // from class: br.com.xp.selectionfilter.SelectionView$onViewCreated$1$1
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // br.com.xp.dynamic.presentation.adapter.renderers.OptionsFilterRenderer.OptionSelectedListener
                public final void onOptionSelected(OptionFilterVO p02, int p12) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 23;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    SelectionView.access$setActualOptionFilterVO$p(this.IsEnabledMessage, p02);
                    SelectionView.access$setSelectedPosition$p(this.IsEnabledMessage, p12);
                    int i7 = IsEnabledMessageCompanion + 63;
                    FlutterError = i7 % 128;
                    if (i7 % 2 != 0) {
                        int i8 = 43 / 0;
                    }
                }

                @Override // br.com.xp.dynamic.presentation.adapter.renderers.OptionsFilterRenderer.OptionSelectedListener
                public final void onItemChosen(OptionFilterVO p02) {
                    int i4 = 2 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    Function1 function1Access$getOnItemTChosen$p = SelectionView.access$getOnItemTChosen$p(this.IsEnabledMessage);
                    if (function1Access$getOnItemTChosen$p != null) {
                        int i5 = IsEnabledMessageCompanion + 51;
                        FlutterError = i5 % 128;
                        int i6 = i5 % 2;
                        function1Access$getOnItemTChosen$p.invoke(p02);
                    }
                    int i7 = IsEnabledMessageCompanion + 73;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                }
            }));
            ViewRenderer<RecyclerView.ViewHolder> renderer = ColorUtils().getRenderer(DynamicComponent.OPTIONFILTER.getType());
            Intrinsics.checkNotNull(renderer, "");
            ((OptionsFilterRenderer) renderer).setSelectedPosition(this.FlutterError);
            Dynamic.DefaultImpls.setViewObjectDiff$default(ColorUtils(), this.ColorUtilsCompanion, false, 2, null);
            int i4 = Messages_gKt + 11;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        somaLoadingButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.selectionfilter.SelectionView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 31;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    SelectionView.m404$r8$lambda$eDElBHpaXS3juzP3TmGJWqDtCM(this.ColorUtilsCompanion, somaLoadingButton, view);
                    throw null;
                }
                SelectionView.m404$r8$lambda$eDElBHpaXS3juzP3TmGJWqDtCM(this.ColorUtilsCompanion, somaLoadingButton, view);
                int i8 = IsEnabledMessage + 99;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 82 / 0;
                }
            }
        });
        textView.setText(this.ColorUtils);
    }

    public static /* synthetic */ void FlutterError$default(SelectionView selectionView, FragmentManager fragmentManager, List list, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 4) != 0) {
            int i4 = ToggleMessage + 85;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            i = 0;
        }
        if ((i2 & 8) != 0) {
            int i6 = ToggleMessage + 1;
            Messages_gKt = i6 % 128;
            if (i6 % 2 == 0) {
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = "Filtro";
        }
        selectionView.FlutterError(fragmentManager, list, i, str);
    }

    private void FlutterError(FragmentManager p0, List<? extends SimpleVO> p1, int p2, String p3) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if ((!isAdded()) && p0.findFragmentByTag("SelectionView") == null) {
            this.FlutterError = p2;
            this.ColorUtils = p3;
            this.ColorUtilsCompanion = p1;
            super.show(p0, "SelectionView");
            int i4 = ToggleMessage + 63;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private void FlutterError(DynamicAdapter dynamicAdapter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dynamicAdapter, "");
        this.IsEnabledMessageCompanion = dynamicAdapter;
        int i4 = Messages_gKt + 59;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ void ColorUtilsCompanion(SelectionView selectionView, SomaLoadingButton somaLoadingButton, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(selectionView, somaLoadingButton);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 71;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$eDElBHpaXS3juzP3TmGJ-WqDtCM, reason: not valid java name */
    public static /* synthetic */ void m404$r8$lambda$eDElBHpaXS3juzP3TmGJWqDtCM(SelectionView selectionView, SomaLoadingButton somaLoadingButton, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(selectionView, somaLoadingButton, view);
        int i4 = Messages_gKt + 67;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
    }
}
