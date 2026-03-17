package br.com.xp.push.pendingItem.fragments.pdf.presentation.normal;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import br.com.xp.push.R;
import br.com.xp.push.databinding.FragmentPdfViewBinding;
import br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment;
import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.dynatrace.android.callback.Callback;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.listener.OnErrorListener;
import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener;
import com.github.barteksc.pdfviewer.listener.OnPageScrollListener;
import com.github.barteksc.pdfviewer.listener.OnRenderListener;
import com.google.android.material.snackbar.Snackbar;
import com.xpinc.soma.buttons.SomaButton;
import io.ktor.client.request.BuildersKt;
import java.io.InputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 52\u00020\u00012\u00020\u00022\u00020\u0003:\u00015B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0017\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u0005J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u0019\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u000fH\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010\u0005R\"\u0010%\u001a\u00020$8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0018\u0010\u0017\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u00104"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/base/BasePendingItemFragment;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IView;", "Lcom/github/barteksc/pdfviewer/listener/OnPageScrollListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Ljava/io/InputStream;", "(Ljava/io/InputStream;)V", "ColorUtils", "", "(F)V", "ColorUtilsCompanion", "showLoading", "hideLoadingNow", "onDestroy", "onDestroyView", "Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewPresenter;", "presenter", "Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewPresenter;", "getPresenter", "()Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewPresenter;", "setPresenter", "(Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewPresenter;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xp/push/databinding/FragmentPdfViewBinding;", "IsEnabledMessage", "Lbr/com/xp/push/databinding/FragmentPdfViewBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewFragment extends BasePendingItemFragment implements PdfViewContract.IView, OnPageScrollListener {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FragmentPdfViewBinding FlutterError;

    @Inject
    public PdfViewPresenter presenter;

    @Inject
    public IReporter reporter;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = i | i9;
        int i11 = ~i;
        int i12 = i9 | (~(i11 | i6));
        int i13 = (~(i5 | i7 | i)) | (~(i8 | i11 | i7));
        int i14 = i6 + i + i4 + ((-619979367) * i2) + (68302741 * i3);
        int i15 = i14 * i14;
        int i16 = (i6 * 561304900) + 382271488 + (561304900 * i) + ((-1585293958) * i10) + (792646979 * i12) + ((-792646979) * i13) + ((-231342080) * i4) + (1615200256 * i2) + ((-1821507584) * i3) + (428933120 * i15);
        int i17 = ((i6 * (-96142684)) - 56799437) + (i * (-96142684)) + (i10 * 1642) + (i12 * (-821)) + (i13 * 821) + (i4 * (-96141863)) + (i2 * (-1380774991)) + (i3 * (-1175232947)) + (i15 * (-118947840));
        int i18 = i16 + (i17 * i17 * (-1369505792));
        if (i18 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i18 == 2) {
            return ColorUtilsCompanion(objArr);
        }
        if (i18 != 3) {
            return i18 != 4 ? FlutterError(objArr) : IsEnabledMessage(objArr);
        }
        PdfViewFragment pdfViewFragment = (PdfViewFragment) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i19 = 2 % 2;
        int i20 = FlutterError + 49;
        ColorUtils = i20 % 128;
        int i21 = i20 % 2;
        Intrinsics.checkNotNullParameter(pdfViewFragment, "");
        pdfViewFragment.hideLoadingNow();
        pdfViewFragment.ColorUtils();
        IReporter reporter = pdfViewFragment.getReporter();
        Intrinsics.checkNotNull(th);
        reporter.FlutterError(th);
        int i22 = FlutterError + 37;
        ColorUtils = i22 % 128;
        int i23 = i22 % 2;
        return null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewFragment$Companion;", "", "<init>", "()V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "Landroidx/fragment/app/Fragment;", "IsEnabledMessage", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)Landroidx/fragment/app/Fragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static Fragment IsEnabledMessage(PendingItem p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            PdfViewFragment pdfViewFragment = new PdfViewFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("pendingItem", p0);
            pdfViewFragment.setArguments(bundle);
            PdfViewFragment pdfViewFragment2 = pdfViewFragment;
            int i2 = IsEnabledMessageCompanion + 81;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return pdfViewFragment2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final PdfViewPresenter getPresenter() {
        int i = 2 % 2;
        PdfViewPresenter pdfViewPresenter = this.presenter;
        if (pdfViewPresenter != null) {
            int i2 = ColorUtils + 55;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return pdfViewPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ColorUtils + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
        return null;
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        IReporter iReporter = this.reporter;
        if (iReporter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return iReporter;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        ConstraintLayout constraintLayoutColorUtilsCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentPdfViewBinding fragmentPdfViewBindingColorUtilsCompanion = FragmentPdfViewBinding.ColorUtilsCompanion(getLayoutInflater(), p1);
        this.FlutterError = fragmentPdfViewBindingColorUtilsCompanion;
        if (fragmentPdfViewBindingColorUtilsCompanion != null) {
            constraintLayoutColorUtilsCompanion = fragmentPdfViewBindingColorUtilsCompanion.ColorUtilsCompanion();
            int i2 = ColorUtils + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        } else {
            int i4 = ColorUtils + 3;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            constraintLayoutColorUtilsCompanion = null;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private static final void ColorUtilsCompanion(PdfViewFragment pdfViewFragment, PendingItem pendingItem) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewFragment, "");
        Intrinsics.checkNotNullParameter(pendingItem, "");
        FullScreenPdfActivity.Companion companion = FullScreenPdfActivity.INSTANCE;
        FragmentActivity activity = pdfViewFragment.getActivity();
        Intrinsics.checkNotNull(activity, "");
        String url = pendingItem.getContent().getUrl();
        String title = pendingItem.getContent().getTitle();
        boolean shared = pendingItem.getContent().getShared();
        pendingItem.getContent().getValidateScroll();
        pdfViewFragment.startActivityForResult(FullScreenPdfActivity.Companion.ColorUtils((AppCompatActivity) activity, url, title, Boolean.valueOf(shared)), 12);
        int i4 = FlutterError + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessage(PendingItem pendingItem, PdfViewFragment pdfViewFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pendingItem, "");
        Intrinsics.checkNotNullParameter(pdfViewFragment, "");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", pendingItem.getContent().getUrl());
        pdfViewFragment.startActivity(Intent.createChooser(intent, "Compartilhar"));
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void FlutterError(PdfViewFragment pdfViewFragment, PendingItem pendingItem) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pdfViewFragment, "");
            BasePendingItemFragment.ColorUtilsCompanion$default(pdfViewFragment, pendingItem, null, 3, null);
        } else {
            Intrinsics.checkNotNullParameter(pdfViewFragment, "");
            BasePendingItemFragment.ColorUtilsCompanion$default(pdfViewFragment, pendingItem, null, 2, null);
        }
        int i3 = FlutterError + 55;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessageCompanion(PdfViewFragment pdfViewFragment, PendingItem pendingItem) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewFragment, "");
        pdfViewFragment.ColorUtilsCompanion(pendingItem);
        int i4 = FlutterError + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        final PendingItem pendingItem = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            getArguments();
            pendingItem.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        Bundle arguments = getArguments();
        if (arguments != null) {
            pendingItem = (PendingItem) arguments.getParcelable("pendingItem");
        } else {
            int i3 = FlutterError + 9;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        if (pendingItem != null) {
            int i5 = ColorUtils + 39;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            PdfViewPresenter.FlutterError(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 1753715929, new Object[]{getPresenter(), pendingItem}, BuildersKt.IsEnabledMessage(), -1753715929);
            getPresenter().IsEnabledMessageCompanion(Boolean.valueOf(pendingItem.getContent().getShared()));
            FlutterError(pendingItem.getContent().getTitle(), pendingItem.getContent().getHeader());
            getPresenter().ColorUtils(pendingItem.getContent().getUrl());
            FragmentPdfViewBinding fragmentPdfViewBinding = this.FlutterError;
            if (fragmentPdfViewBinding != null) {
                fragmentPdfViewBinding.WakelockPlusApi.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment$$ExternalSyntheticLambda3
                    private static int ColorUtilsCompanion = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = 2 % 2;
                        int i8 = ColorUtilsCompanion + 123;
                        IsEnabledMessageCompanion = i8 % 128;
                        int i9 = i8 % 2;
                        PdfViewFragment pdfViewFragment = this.FlutterError;
                        if (i9 != 0) {
                            PdfViewFragment.$r8$lambda$pG1jbdsHrR5r8SBsCWnWxRx8YP4(pdfViewFragment, pendingItem, view);
                            return;
                        }
                        PdfViewFragment.$r8$lambda$pG1jbdsHrR5r8SBsCWnWxRx8YP4(pdfViewFragment, pendingItem, view);
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                });
                fragmentPdfViewBinding.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment$$ExternalSyntheticLambda4
                    private static int IsEnabledMessage = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = 2 % 2;
                        int i8 = IsEnabledMessageCompanion + 87;
                        IsEnabledMessage = i8 % 128;
                        int i9 = i8 % 2;
                        PendingItem pendingItem2 = pendingItem;
                        if (i9 != 0) {
                            PdfViewFragment.m371$r8$lambda$qCOu1cXPW7H2znOfYcgyQnMjhg(pendingItem2, this, view);
                            return;
                        }
                        PdfViewFragment.m371$r8$lambda$qCOu1cXPW7H2znOfYcgyQnMjhg(pendingItem2, this, view);
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                });
                fragmentPdfViewBinding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment$$ExternalSyntheticLambda5
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = 2 % 2;
                        int i8 = ColorUtilsCompanion + 35;
                        FlutterError = i8 % 128;
                        int i9 = i8 % 2;
                        PdfViewFragment pdfViewFragment = this.IsEnabledMessageCompanion;
                        if (i9 == 0) {
                            PdfViewFragment.$r8$lambda$uiw7jiUCgxED8FSs25Rze0xcxJ8(pdfViewFragment, pendingItem, view);
                        } else {
                            PdfViewFragment.$r8$lambda$uiw7jiUCgxED8FSs25Rze0xcxJ8(pdfViewFragment, pendingItem, view);
                            throw null;
                        }
                    }
                });
                fragmentPdfViewBinding.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment$$ExternalSyntheticLambda6
                    private static int ColorUtils = 1;
                    private static int ColorUtilsCompanion;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = 2 % 2;
                        int i8 = ColorUtilsCompanion + 91;
                        ColorUtils = i8 % 128;
                        if (i8 % 2 == 0) {
                            PdfViewFragment.$r8$lambda$htlIUCYvwZO0Ire34K_AVvufu2U(this.IsEnabledMessage, pendingItem, view);
                            int i9 = 7 / 0;
                        } else {
                            PdfViewFragment.$r8$lambda$htlIUCYvwZO0Ire34K_AVvufu2U(this.IsEnabledMessage, pendingItem, view);
                        }
                        int i10 = ColorUtilsCompanion + 21;
                        ColorUtils = i10 % 128;
                        if (i10 % 2 != 0) {
                            return;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                });
                if (!pendingItem.getContent().getValidateScroll()) {
                    return;
                }
                int i7 = ColorUtils + 125;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                fragmentPdfViewBinding.IsEnabledMessageCompanion.setEnabled(false);
                fragmentPdfViewBinding.IsEnabledMessage.setEnabled(false);
                int i9 = FlutterError + 61;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
            }
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PdfViewFragment pdfViewFragment = (PdfViewFragment) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int iIntValue2 = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        if (iIntValue != 12) {
            return null;
        }
        int i2 = FlutterError;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 92 / 0;
            if (iIntValue2 != -1) {
                return null;
            }
        } else if (iIntValue2 != -1) {
            return null;
        }
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        pdfViewFragment.ColorUtilsCompanion(i5 % 2 == 0 ? 0.0f : 1.0f);
        return null;
    }

    private final void FlutterError(String p0, String p1) {
        int i = 2 % 2;
        FragmentPdfViewBinding fragmentPdfViewBinding = this.FlutterError;
        if (fragmentPdfViewBinding != null) {
            fragmentPdfViewBinding.ToggleMessage.setText(p0);
            fragmentPdfViewBinding.WakelockPlusApiCompanion.setText(p1);
            int i2 = ColorUtils + 89;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ColorUtils + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract.IView
    public final void IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        Drawable drawableIsEnabledMessageCompanion = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            drawableIsEnabledMessageCompanion.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FragmentPdfViewBinding fragmentPdfViewBinding = this.FlutterError;
        if (fragmentPdfViewBinding != null) {
            fragmentPdfViewBinding.IsEnabledMessage.setText(p1);
            fragmentPdfViewBinding.IsEnabledMessageCompanion.setText(p0);
            SomaButton somaButton = fragmentPdfViewBinding.IsEnabledMessageCompanion;
            Context context = getContext();
            if (context != null) {
                int i3 = ColorUtils + 45;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                drawableIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.drawable.ColorUtils);
            }
            somaButton.setBackground(drawableIsEnabledMessageCompanion);
            int i5 = ColorUtils + 109;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    private static final void IsEnabledMessageCompanion(PdfViewFragment pdfViewFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pdfViewFragment, "");
            pdfViewFragment.hideLoadingNow();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pdfViewFragment, "");
        pdfViewFragment.hideLoadingNow();
        int i3 = ColorUtils + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ColorUtils(PdfViewFragment pdfViewFragment, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(pdfViewFragment, "");
        if (i == 1) {
            int i5 = FlutterError + 93;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            pdfViewFragment.ColorUtilsCompanion(1.0f);
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract.IView
    public final void FlutterError(InputStream p0) {
        PDFView pDFView;
        PDFView.Configurator configuratorFromStream;
        PDFView.Configurator configuratorEnableSwipe;
        PDFView.Configurator configuratorOnLoad;
        PDFView.Configurator configuratorOnRender;
        PDFView.Configurator configuratorOnError;
        PDFView.Configurator configuratorOnPageScroll;
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentPdfViewBinding fragmentPdfViewBinding = this.FlutterError;
        if (fragmentPdfViewBinding == null || (pDFView = fragmentPdfViewBinding.FlutterError) == null || (configuratorFromStream = pDFView.fromStream(p0)) == null) {
            return;
        }
        int i3 = ColorUtils + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PDFView.Configurator configuratorDefaultPage = configuratorFromStream.defaultPage(0);
        if (configuratorDefaultPage == null || (configuratorEnableSwipe = configuratorDefaultPage.enableSwipe(true)) == null || (configuratorOnLoad = configuratorEnableSwipe.onLoad(new OnLoadCompleteListener() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener
            public final void IsEnabledMessage(int i5) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 123;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    PdfViewFragment.$r8$lambda$VdBfowFM1vNowIljijG5FBF_cTQ(this.ColorUtils, i5);
                    throw null;
                }
                PdfViewFragment.$r8$lambda$VdBfowFM1vNowIljijG5FBF_cTQ(this.ColorUtils, i5);
                int i8 = FlutterError + 79;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
            }
        })) == null || (configuratorOnRender = configuratorOnLoad.onRender(new OnRenderListener() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // com.github.barteksc.pdfviewer.listener.OnRenderListener
            public final void IsEnabledMessage(int i5) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 91;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                PdfViewFragment.$r8$lambda$kO7hA4z0llQTjVR0aYl2I5GvTK8(this.IsEnabledMessageCompanion, i5);
                int i9 = ColorUtilsCompanion + 97;
                FlutterError = i9 % 128;
                if (i9 % 2 != 0) {
                    throw null;
                }
            }
        })) == null || (configuratorOnError = configuratorOnRender.onError(new OnErrorListener() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // com.github.barteksc.pdfviewer.listener.OnErrorListener
            public final void ColorUtilsCompanion(Throwable th) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 81;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                PdfViewFragment.$r8$lambda$ufeOZKzBMCgNPJUpvLh8FHBq0J0(this.IsEnabledMessageCompanion, th);
                int i8 = ColorUtilsCompanion + 11;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    throw null;
                }
            }
        })) == null || (configuratorOnPageScroll = configuratorOnError.onPageScroll(this)) == null) {
            return;
        }
        configuratorOnPageScroll.load();
    }

    @Override // br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract.IView
    public final void ColorUtils() {
        FragmentPdfViewBinding fragmentPdfViewBinding;
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentPdfViewBinding = this.FlutterError;
            int i3 = 6 / 0;
            if (fragmentPdfViewBinding == null) {
                return;
            }
        } else {
            fragmentPdfViewBinding = this.FlutterError;
            if (fragmentPdfViewBinding == null) {
                return;
            }
        }
        Snackbar.make(fragmentPdfViewBinding.FlutterError, "Não foi possível abrir a visualização do arquivo", -1).show();
        int i4 = FlutterError + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PdfViewFragment pdfViewFragment = (PdfViewFragment) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        pdfViewFragment.ColorUtilsCompanion(fFloatValue);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 51;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026 A[PHI: r5
      0x0026: PHI (r5v9 com.xpinc.soma.buttons.SomaButton) = (r5v8 com.xpinc.soma.buttons.SomaButton), (r5v10 com.xpinc.soma.buttons.SomaButton) binds: [B:12:0x0024, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion(float r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 1065353216(0x3f800000, float:1.0)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L34
            br.com.xp.push.databinding.FragmentPdfViewBinding r5 = r4.FlutterError
            r1 = 1
            if (r5 == 0) goto L29
            int r2 = br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment.ColorUtils
            int r2 = r2 + 115
            int r3 = r2 % 128
            br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment.FlutterError = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L22
            com.xpinc.soma.buttons.SomaButton r5 = r5.IsEnabledMessageCompanion
            r2 = 50
            int r2 = r2 / 0
            if (r5 == 0) goto L29
            goto L26
        L22:
            com.xpinc.soma.buttons.SomaButton r5 = r5.IsEnabledMessageCompanion
            if (r5 == 0) goto L29
        L26:
            r5.setEnabled(r1)
        L29:
            br.com.xp.push.databinding.FragmentPdfViewBinding r5 = r4.FlutterError
            if (r5 == 0) goto L34
            com.xpinc.soma.buttons.SomaButton r5 = r5.IsEnabledMessage
            if (r5 == 0) goto L34
            r5.setEnabled(r1)
        L34:
            int r5 = br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment.FlutterError
            int r5 = r5 + 65
            int r1 = r5 % 128
            br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment.ColorUtils = r1
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewFragment.ColorUtilsCompanion(float):void");
    }

    @Override // br.com.xp.base.BaseFragment, br.com.xp.base.BaseMvpView
    public final void showLoading() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        FragmentPdfViewBinding fragmentPdfViewBinding = this.FlutterError;
        if (fragmentPdfViewBinding != null) {
            int i5 = i2 + 15;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            ProgressBar progressBar = fragmentPdfViewBinding.ToggleMessageCompanion;
            if (progressBar != null) {
                int i7 = ColorUtils + 43;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                progressBar.setVisibility(0);
            }
        }
        int i9 = FlutterError + 35;
        ColorUtils = i9 % 128;
        if (i9 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseFragment, br.com.xp.base.BaseMvpView
    public final void hideLoadingNow() {
        ProgressBar progressBar;
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        FragmentPdfViewBinding fragmentPdfViewBinding = this.FlutterError;
        if (fragmentPdfViewBinding == null || (progressBar = fragmentPdfViewBinding.ToggleMessageCompanion) == null) {
            return;
        }
        int i3 = FlutterError + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        progressBar.setVisibility(8);
        int i5 = ColorUtils + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract.IView
    public final void FlutterError() {
        SomaButton somaButton;
        ImageView imageView;
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FragmentPdfViewBinding fragmentPdfViewBinding = this.FlutterError;
        if (fragmentPdfViewBinding != null && (imageView = fragmentPdfViewBinding.ColorUtilsCompanion) != null) {
            int i4 = FlutterError + 7;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(0);
            }
        }
        FragmentPdfViewBinding fragmentPdfViewBinding2 = this.FlutterError;
        if (fragmentPdfViewBinding2 == null || (somaButton = fragmentPdfViewBinding2.ColorUtils) == null) {
            return;
        }
        somaButton.setVisibility(0);
        int i5 = FlutterError + 53;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        getPresenter().detachView();
        super.onDestroy();
        int i4 = FlutterError + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 15 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ImageView imageView;
        PdfViewFragment pdfViewFragment = (PdfViewFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FragmentPdfViewBinding fragmentPdfViewBinding = pdfViewFragment.FlutterError;
            obj.hashCode();
            throw null;
        }
        FragmentPdfViewBinding fragmentPdfViewBinding2 = pdfViewFragment.FlutterError;
        if (fragmentPdfViewBinding2 != null && (imageView = fragmentPdfViewBinding2.ColorUtilsCompanion) != null) {
            imageView.setVisibility(4);
        }
        FragmentPdfViewBinding fragmentPdfViewBinding3 = pdfViewFragment.FlutterError;
        if (fragmentPdfViewBinding3 != null) {
            int i3 = ColorUtils + 55;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            SomaButton somaButton = fragmentPdfViewBinding3.ColorUtils;
            if (somaButton != null) {
                somaButton.setVisibility(4);
            }
        }
        int i5 = FlutterError + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.FlutterError = null;
        int i4 = ColorUtils + 65;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PdfViewFragment pdfViewFragment = (PdfViewFragment) objArr[0];
        PendingItem pendingItem = (PendingItem) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(pdfViewFragment, pendingItem);
                Callback.onClick_exit();
                return null;
            }
            IsEnabledMessageCompanion(pdfViewFragment, pendingItem);
            Callback.onClick_exit();
            int i4 = 84 / 0;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        int i4 = ColorUtils + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setPresenter(PdfViewPresenter pdfViewPresenter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewPresenter, "");
        this.presenter = pdfViewPresenter;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.github.barteksc.pdfviewer.listener.OnPageScrollListener
    public final void IsEnabledMessageCompanion(float f) {
        Object[] objArr = {this, Float.valueOf(f)};
        FlutterError(219355138, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), objArr, -219355136);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int p0, int p1, Intent p2) {
        Object[] objArr = {this, Integer.valueOf(p0), Integer.valueOf(p1), p2};
        FlutterError(974294318, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), objArr, -974294314);
    }

    @Override // br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract.IView
    public final void IsEnabledMessageCompanion() {
        int iColorUtils = SafeObserver.ColorUtils();
        FlutterError(-1697327477, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), iColorUtils, new Object[]{this}, 1697327478);
    }

    private static final void ColorUtilsCompanion(PdfViewFragment pdfViewFragment, Throwable th) {
        int iColorUtils = SafeObserver.ColorUtils();
        FlutterError(1349121828, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), iColorUtils, new Object[]{pdfViewFragment, th}, -1349121825);
    }

    private static /* synthetic */ void IsEnabledMessage(PdfViewFragment pdfViewFragment, PendingItem pendingItem, View view) {
        int iColorUtils = SafeObserver.ColorUtils();
        FlutterError(1849387912, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), iColorUtils, new Object[]{pdfViewFragment, pendingItem, view}, -1849387912);
    }

    private static /* synthetic */ void ColorUtilsCompanion(PdfViewFragment pdfViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(pdfViewFragment, pendingItem);
            Callback.onClick_exit();
            int i4 = FlutterError + 115;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 63 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(PendingItem pendingItem, PdfViewFragment pdfViewFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(pendingItem, pdfViewFragment);
                Callback.onClick_exit();
                int i4 = 65 / 0;
            } else {
                IsEnabledMessage(pendingItem, pdfViewFragment);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(PdfViewFragment pdfViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(pdfViewFragment, pendingItem);
            Callback.onClick_exit();
            int i4 = ColorUtils + 119;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$uiw7jiUCgxED8FSs25Rze0xcxJ8(PdfViewFragment pdfViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(pdfViewFragment, pendingItem, view);
        int i4 = ColorUtils + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$ufeOZKzBMCgNPJUpvLh8FHBq0J0(PdfViewFragment pdfViewFragment, Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = SafeObserver.ColorUtils();
        FlutterError(1349121828, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), iColorUtils, new Object[]{pdfViewFragment, th}, -1349121825);
        int i4 = ColorUtils + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$qCOu1cXPW7H2-znOfYcgyQnMjhg, reason: not valid java name */
    public static /* synthetic */ void m371$r8$lambda$qCOu1cXPW7H2znOfYcgyQnMjhg(PendingItem pendingItem, PdfViewFragment pdfViewFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(pendingItem, pdfViewFragment, view);
        int i4 = ColorUtils + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$pG1jbdsHrR5r8SBsCWnWxRx8YP4(PdfViewFragment pdfViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(pdfViewFragment, pendingItem, view);
        int i4 = ColorUtils + 65;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$kO7hA4z0llQTjVR0aYl2I5GvTK8(PdfViewFragment pdfViewFragment, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils(pdfViewFragment, i);
        int i5 = ColorUtils + 11;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void $r8$lambda$htlIUCYvwZO0Ire34K_AVvufu2U(PdfViewFragment pdfViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = SafeObserver.ColorUtils();
        FlutterError(1849387912, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), iColorUtils, new Object[]{pdfViewFragment, pendingItem, view}, -1849387912);
        int i4 = FlutterError + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$VdBfowFM1vNowIljijG5FBF_cTQ(PdfViewFragment pdfViewFragment, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion(pdfViewFragment);
        int i5 = FlutterError + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }
}
