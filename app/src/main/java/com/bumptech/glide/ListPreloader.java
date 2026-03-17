package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Executors;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes9.dex */
public class ListPreloader<T> implements AbsListView.OnScrollListener {
    private final int ColorUtils;
    private int ColorUtilsCompanion;
    private int FlutterError;
    private int IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private final PreloadTargetQueue Messages_gKt;
    private final PreloadSizeProvider<T> ToggleMessage;
    private final RequestManager ToggleMessageCompanion;
    private int WakelockPlusApi;
    private final PreloadModelProvider<T> WakelockPlusApiCompanion;

    public interface PreloadModelProvider<U> {
        RequestBuilder<?> ColorUtils();

        List<U> ColorUtilsCompanion();
    }

    public interface PreloadSizeProvider<T> {
        int[] IsEnabledMessageCompanion();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        this.WakelockPlusApi = i3;
        int i4 = this.IsEnabledMessage;
        if (i > i4) {
            IsEnabledMessageCompanion(i2 + i, true);
        } else if (i < i4) {
            IsEnabledMessageCompanion(i, false);
        }
        this.IsEnabledMessage = i;
    }

    private void IsEnabledMessageCompanion(int i, boolean z) {
        int iMin;
        int iMax;
        if (this.IsEnabledMessageCompanion != z) {
            this.IsEnabledMessageCompanion = z;
            for (int i2 = 0; i2 < this.Messages_gKt.IsEnabledMessageCompanion.size(); i2++) {
                this.ToggleMessageCompanion.ColorUtils(this.Messages_gKt.FlutterError(0, 0));
            }
        }
        int i3 = (z ? this.ColorUtils : -this.ColorUtils) + i;
        if (i < i3) {
            iMax = Math.max(this.ColorUtilsCompanion, i);
            iMin = i3;
        } else {
            iMin = Math.min(this.FlutterError, i);
            iMax = i3;
        }
        int iMin2 = Math.min(this.WakelockPlusApi, iMin);
        int iMin3 = Math.min(this.WakelockPlusApi, Math.max(0, iMax));
        if (i < i3) {
            for (int i4 = iMin3; i4 < iMin2; i4++) {
                ColorUtilsCompanion(this.WakelockPlusApiCompanion.ColorUtilsCompanion(), i4, true);
            }
        } else {
            for (int i5 = iMin2 - 1; i5 >= iMin3; i5--) {
                ColorUtilsCompanion(this.WakelockPlusApiCompanion.ColorUtilsCompanion(), i5, false);
            }
        }
        this.FlutterError = iMin3;
        this.ColorUtilsCompanion = iMin2;
    }

    private void ColorUtilsCompanion(List<T> list, int i, boolean z) {
        int size = list.size();
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                ColorUtilsCompanion(list.get(i2));
            }
            return;
        }
        for (int i3 = size - 1; i3 >= 0; i3--) {
            ColorUtilsCompanion(list.get(i3));
        }
    }

    private void ColorUtilsCompanion(T t) {
        int[] iArrIsEnabledMessageCompanion;
        RequestBuilder<?> requestBuilderColorUtils;
        if (t == null || (iArrIsEnabledMessageCompanion = this.ToggleMessage.IsEnabledMessageCompanion()) == null || (requestBuilderColorUtils = this.WakelockPlusApiCompanion.ColorUtils()) == null) {
            return;
        }
        requestBuilderColorUtils.ColorUtilsCompanion(this.Messages_gKt.FlutterError(iArrIsEnabledMessageCompanion[0], iArrIsEnabledMessageCompanion[1]), null, requestBuilderColorUtils, Executors.FlutterError());
    }

    static final class PreloadTargetQueue {
        final Queue<PreloadTarget> IsEnabledMessageCompanion;

        public final PreloadTarget FlutterError(int i, int i2) {
            PreloadTarget preloadTargetPoll = this.IsEnabledMessageCompanion.poll();
            this.IsEnabledMessageCompanion.offer(preloadTargetPoll);
            preloadTargetPoll.IsEnabledMessageCompanion = i;
            preloadTargetPoll.ColorUtilsCompanion = i2;
            return preloadTargetPoll;
        }
    }

    static final class PreloadTarget implements Target<Object> {
        int ColorUtilsCompanion;
        private Request FlutterError;
        int IsEnabledMessageCompanion;

        @Override // com.bumptech.glide.manager.LifecycleListener
        public final void ColorUtils() {
        }

        @Override // com.bumptech.glide.request.target.Target
        public final void ColorUtils(Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public final void ColorUtils(SizeReadyCallback sizeReadyCallback) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public final void ColorUtilsCompanion(Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.Target
        public final void ColorUtilsCompanion(Object obj, Transition<? super Object> transition) {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        public final void FlutterError() {
        }

        @Override // com.bumptech.glide.manager.LifecycleListener
        public final void IsEnabledMessage() {
        }

        @Override // com.bumptech.glide.request.target.Target
        public final void IsEnabledMessage(Drawable drawable) {
        }

        PreloadTarget() {
        }

        @Override // com.bumptech.glide.request.target.Target
        public final void ColorUtilsCompanion(SizeReadyCallback sizeReadyCallback) {
            sizeReadyCallback.ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        }

        @Override // com.bumptech.glide.request.target.Target
        public final void IsEnabledMessageCompanion(Request request) {
            this.FlutterError = request;
        }

        @Override // com.bumptech.glide.request.target.Target
        public final Request ColorUtilsCompanion() {
            return this.FlutterError;
        }
    }
}
