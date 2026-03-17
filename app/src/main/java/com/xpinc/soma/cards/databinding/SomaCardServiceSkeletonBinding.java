package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardServiceSkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    private final View Messages_gKt;

    private SomaCardServiceSkeletonBinding(View view, View view2, View view3, View view4, View view5, View view6) {
        this.Messages_gKt = view;
        this.FlutterError = view2;
        this.IsEnabledMessageCompanion = view3;
        this.IsEnabledMessage = view4;
        this.ColorUtils = view5;
        this.ColorUtilsCompanion = view6;
    }

    public static SomaCardServiceSkeletonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        layoutInflater.inflate(R.layout.ITrustedWebActivityCallback, viewGroup);
        int i = R.id.MediaControllerCompatCallbackMessageHandler;
        View viewFindChildViewById5 = ViewBindings.findChildViewById(viewGroup, i);
        if (viewFindChildViewById5 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewGroup, (i = R.id.IMediaSession_Parcel))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewGroup, (i = R.id.MediaControllerCompatCallbackStubCompat))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewGroup, (i = R.id.MediaControllerCompatMediaControllerImpl))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewGroup, (i = R.id.MediaControllerCompatMediaControllerImplApi29))) != null) {
            return new SomaCardServiceSkeletonBinding(viewGroup, viewFindChildViewById5, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.Messages_gKt;
    }
}
