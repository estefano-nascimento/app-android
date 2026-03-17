package br.com.xpinc.stock.searchasset.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.searchasset.R;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class SearchAssetActivityBinding implements ViewBinding {
    private static int ICustomTabsCallbackDefault = 0;
    private static int ICustomTabsCallbackStubProxy = 1;
    public final SomaTextView ArtificialStackFrames;
    public final View ColorUtils;
    public final Guideline ColorUtilsCompanion;
    public final SearchAssetLoadingBinding CoroutineDebuggingKt;
    public final SomaXpFeedbackMessageView FlutterError;
    private final ConstraintLayout ICustomTabsCallback;
    public final Guideline IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final ImageView Messages_gKt;
    public final RecyclerView ToggleMessage;
    public final ConstraintLayout ToggleMessageCompanion;
    public final FrameLayout WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCodec;
    public final ImageView WakelockPlusApiCompanion;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final FrameLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaTextView WakelockPlusApiCompanioncodec2;
    public final SearchViewBinding _BOUNDARY;
    public final SomaToolbar _CREATION;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 81;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ICustomTabsCallbackDefault + 15;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SearchAssetActivityBinding(ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, View view, ConstraintLayout constraintLayout2, SomaXpFeedbackMessageView somaXpFeedbackMessageView, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout3, RecyclerView recyclerView, FrameLayout frameLayout2, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, SearchViewBinding searchViewBinding, SearchAssetLoadingBinding searchAssetLoadingBinding, SomaToolbar somaToolbar) {
        this.ICustomTabsCallback = constraintLayout;
        this.ColorUtilsCompanion = guideline;
        this.IsEnabledMessage = guideline2;
        this.ColorUtils = view;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.FlutterError = somaXpFeedbackMessageView;
        this.WakelockPlusApi = frameLayout;
        this.WakelockPlusApiCompanion = imageView;
        this.Messages_gKt = imageView2;
        this.ToggleMessageCompanion = constraintLayout3;
        this.ToggleMessage = recyclerView;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = frameLayout2;
        this.WakelockPlusApiCodec = somaTextView;
        this.WakelockPlusApiCompanioncodec2 = somaTextView2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView3;
        this.ArtificialStackFrames = somaTextView4;
        this._BOUNDARY = searchViewBinding;
        this.CoroutineDebuggingKt = searchAssetLoadingBinding;
        this._CREATION = somaToolbar;
    }

    public static SearchAssetActivityBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 45;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        SearchAssetActivityBinding searchAssetActivityBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i4 = ICustomTabsCallbackDefault + 11;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return searchAssetActivityBindingColorUtilsCompanion;
    }

    private static SearchAssetActivityBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStubProxy + 101;
        ICustomTabsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.ColorUtilsCompanion;
            z = true;
        } else {
            i = R.layout.ColorUtilsCompanion;
            z = false;
        }
        SearchAssetActivityBinding searchAssetActivityBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = ICustomTabsCallbackDefault + 33;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return searchAssetActivityBindingIsEnabledMessageCompanion;
    }

    private static SearchAssetActivityBinding IsEnabledMessageCompanion(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessage;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i2);
        if (guideline != null) {
            int i3 = ICustomTabsCallbackDefault + 103;
            ICustomTabsCallbackStubProxy = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            i2 = R.id.FlutterError;
            Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i2);
            if (guideline2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.ColorUtilsCompanion))) != null) {
                i2 = R.id.ToggleMessageCompanion;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                if (constraintLayout != null) {
                    i2 = R.id.WakelockPlusApi;
                    SomaXpFeedbackMessageView somaXpFeedbackMessageView = (SomaXpFeedbackMessageView) ViewBindings.findChildViewById(view, i2);
                    if (somaXpFeedbackMessageView != null) {
                        int i4 = ICustomTabsCallbackDefault + 63;
                        ICustomTabsCallbackStubProxy = i4 % 128;
                        int i5 = i4 % 2;
                        i2 = R.id.WakelockPlusApiCompanion;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                        if (frameLayout != null) {
                            i2 = R.id.Messages_gKt;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                            if (imageView != null) {
                                i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                                if (imageView2 != null) {
                                    i2 = R.id.ArtificialStackFrames;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                                    if (constraintLayout2 != null) {
                                        i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
                                        if (recyclerView != null) {
                                            int i6 = ICustomTabsCallbackDefault + 101;
                                            ICustomTabsCallbackStubProxy = i6 % 128;
                                            if (i6 % 2 == 0) {
                                                obj.hashCode();
                                                throw null;
                                            }
                                            i2 = R.id.WakelockPlusApiCompanioncodec2;
                                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                                            if (frameLayout2 != null) {
                                                i2 = R.id.WakelockPlusApiCodec;
                                                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                                if (somaTextView != null) {
                                                    int i7 = ICustomTabsCallbackDefault + 67;
                                                    ICustomTabsCallbackStubProxy = i7 % 128;
                                                    if (i7 % 2 == 0) {
                                                        throw null;
                                                    }
                                                    i2 = R.id._CREATION;
                                                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                                    if (somaTextView2 != null) {
                                                        int i8 = ICustomTabsCallbackDefault + 123;
                                                        ICustomTabsCallbackStubProxy = i8 % 128;
                                                        if (i8 % 2 == 0) {
                                                            obj.hashCode();
                                                            throw null;
                                                        }
                                                        i2 = R.id._BOUNDARY;
                                                        SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                                        if (somaTextView3 != null) {
                                                            int i9 = ICustomTabsCallbackDefault + 1;
                                                            ICustomTabsCallbackStubProxy = i9 % 128;
                                                            int i10 = i9 % 2;
                                                            i2 = R.id.ICustomTabsCallbackDefault;
                                                            SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                                            if (somaTextView4 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i2 = R.id.ICustomTabsCallback))) != null) {
                                                                SearchViewBinding searchViewBindingColorUtilsCompanion = SearchViewBinding.ColorUtilsCompanion(viewFindChildViewById2);
                                                                i2 = R.id.ICustomTabsCallbackStubProxy;
                                                                View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i2);
                                                                if (viewFindChildViewById3 != null) {
                                                                    SearchAssetLoadingBinding searchAssetLoadingBindingColorUtils = SearchAssetLoadingBinding.ColorUtils(viewFindChildViewById3);
                                                                    i2 = R.id.ICustomTabsService_Parcel;
                                                                    SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i2);
                                                                    if (somaToolbar != null) {
                                                                        return new SearchAssetActivityBinding((ConstraintLayout) view, guideline, guideline2, viewFindChildViewById, constraintLayout, somaXpFeedbackMessageView, frameLayout, imageView, imageView2, constraintLayout2, recyclerView, frameLayout2, somaTextView, somaTextView2, somaTextView3, somaTextView4, searchViewBindingColorUtilsCompanion, searchAssetLoadingBindingColorUtils, somaToolbar);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 23;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ICustomTabsCallback;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
