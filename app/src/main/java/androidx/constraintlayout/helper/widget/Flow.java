package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.VirtualLayout;

/* JADX INFO: loaded from: classes6.dex */
public class Flow extends VirtualLayout {
    private androidx.constraintlayout.solver.widgets.Flow FlutterError;

    public Flow(Context context) {
        super(context);
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onMeasure(int i, int i2) {
        IsEnabledMessageCompanion(this.FlutterError, i, i2);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public final void IsEnabledMessageCompanion(androidx.constraintlayout.solver.widgets.VirtualLayout virtualLayout, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (virtualLayout != null) {
            virtualLayout.IsEnabledMessage(mode, size, mode2, size2);
            setMeasuredDimension(virtualLayout.MediaMetadataCompat, virtualLayout.MediaMetadataCompat1);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void ColorUtilsCompanion(ConstraintSet.Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        super.ColorUtilsCompanion(constraint, helperWidget, layoutParams, sparseArray);
        if (helperWidget instanceof androidx.constraintlayout.solver.widgets.Flow) {
            androidx.constraintlayout.solver.widgets.Flow flow = (androidx.constraintlayout.solver.widgets.Flow) helperWidget;
            if (layoutParams.ITrustedWebActivityServiceStub != -1) {
                flow.MediaBrowserCompatSearchCallback = layoutParams.ITrustedWebActivityServiceStub;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public final void ColorUtilsCompanion(AttributeSet attributeSet) {
        super.ColorUtilsCompanion(attributeSet);
        this.FlutterError = new androidx.constraintlayout.solver.widgets.Flow();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.CoroutineDebuggingKt);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index != R.styleable.ICustomTabsServiceDefault) {
                    if (index == R.styleable.IEngagementSignalsCallback) {
                        androidx.constraintlayout.solver.widgets.Flow flow = this.FlutterError;
                        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                        flow.RatingCompat1 = dimensionPixelSize;
                        flow.RatingCompatStyle = dimensionPixelSize;
                        flow.MediaMetadataCompatBuilder = dimensionPixelSize;
                        flow.RatingCompatApi19Impl = dimensionPixelSize;
                        flow.RatingCompat = dimensionPixelSize;
                        flow.RatingCompatStarStyle = dimensionPixelSize;
                    } else if (index == R.styleable.IPostMessageServiceDefault) {
                        androidx.constraintlayout.solver.widgets.Flow flow2 = this.FlutterError;
                        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                        flow2.RatingCompat = dimensionPixelSize2;
                        flow2.IMediaControllerCallbackStubProxy = dimensionPixelSize2;
                        flow2.IMediaControllerCallbackStub = dimensionPixelSize2;
                    } else if (index != R.styleable.IEngagementSignalsCallbackDefault) {
                        if (index == R.styleable.ICustomTabsService_Parcel) {
                            androidx.constraintlayout.solver.widgets.Flow flow3 = this.FlutterError;
                            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                            flow3.RatingCompat1 = dimensionPixelSize3;
                            flow3.IMediaControllerCallbackStubProxy = dimensionPixelSize3;
                        } else if (index != R.styleable.IEngagementSignalsCallback_Parcel) {
                            if (index == R.styleable.ICustomTabsServiceStubProxy) {
                                androidx.constraintlayout.solver.widgets.Flow flow4 = this.FlutterError;
                                int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                                flow4.MediaMetadataCompatBuilder = dimensionPixelSize4;
                                flow4.IMediaControllerCallbackStub = dimensionPixelSize4;
                            } else if (index != R.styleable.ICustomTabsServiceStub) {
                                if (index != R.styleable.AudioAttributesImplApi26Parcelizer) {
                                    if (index != R.styleable.INotificationSideChannelDefault) {
                                        if (index != R.styleable.AudioAttributesImplApi21Parcelizer) {
                                            if (index != R.styleable.ITrustedWebActivityCallbackStub) {
                                                if (index != R.styleable.ITrustedWebActivityService_Parcel) {
                                                    if (index != R.styleable.ITrustedWebActivityCallback_Parcel) {
                                                        if (index != R.styleable.INotificationSideChannel_Parcel) {
                                                            if (index != R.styleable.ITrustedWebActivityService) {
                                                                if (index != R.styleable.IPostMessageServiceStubProxy) {
                                                                    if (index != R.styleable.INotificationSideChannel) {
                                                                        if (index != R.styleable.ITrustedWebActivityCallbackStubProxy) {
                                                                            if (index != R.styleable.ITrustedWebActivityServiceStub) {
                                                                                if (index != R.styleable.RemoteActionCompatParcelizer) {
                                                                                    if (index != R.styleable.ITrustedWebActivityServiceDefault) {
                                                                                        if (index != R.styleable.INotificationSideChannelStub) {
                                                                                            if (index != R.styleable.ITrustedWebActivityServiceStubProxy) {
                                                                                                if (index != R.styleable.INotificationSideChannelStubProxy) {
                                                                                                    if (index == R.styleable.read) {
                                                                                                        this.FlutterError.MediaBrowserCompatMediaItem1 = typedArrayObtainStyledAttributes.getInt(index, -1);
                                                                                                    }
                                                                                                } else {
                                                                                                    this.FlutterError.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                                                                                                }
                                                                                            } else {
                                                                                                this.FlutterError.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                                                                                            }
                                                                                        } else {
                                                                                            this.FlutterError.MediaBrowserCompatServiceBinderWrapper = typedArrayObtainStyledAttributes.getInt(index, 2);
                                                                                        }
                                                                                    } else {
                                                                                        this.FlutterError.MediaBrowserCompatMediaBrowserImplBase6 = typedArrayObtainStyledAttributes.getInt(index, 2);
                                                                                    }
                                                                                } else {
                                                                                    this.FlutterError.MediaBrowserCompatSearchResultReceiver = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                                                                                }
                                                                            } else {
                                                                                this.FlutterError.MediaBrowserCompatMediaItem = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                                                                            }
                                                                        } else {
                                                                            this.FlutterError.IsEnabledMessage = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                                                                        }
                                                                    } else {
                                                                        this.FlutterError.MediaBrowserCompatMediaBrowserServiceCallbackImpl = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                                                                    }
                                                                } else {
                                                                    this.FlutterError.FlutterError = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                                                                }
                                                            } else {
                                                                this.FlutterError.MediaBrowserCompatMediaBrowserImplBase2 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                                                            }
                                                        } else {
                                                            this.FlutterError.MediaBrowserCompatSubscription = typedArrayObtainStyledAttributes.getInt(index, 0);
                                                        }
                                                    } else {
                                                        this.FlutterError.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getInt(index, 0);
                                                    }
                                                } else {
                                                    this.FlutterError.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection = typedArrayObtainStyledAttributes.getInt(index, 0);
                                                }
                                            } else {
                                                this.FlutterError.ColorUtils = typedArrayObtainStyledAttributes.getInt(index, 0);
                                            }
                                        } else {
                                            this.FlutterError.MediaBrowserCompatSubscriptionCallback = typedArrayObtainStyledAttributes.getInt(index, 0);
                                        }
                                    } else {
                                        this.FlutterError.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1 = typedArrayObtainStyledAttributes.getInt(index, 0);
                                    }
                                } else {
                                    this.FlutterError.MediaDescriptionCompat1 = typedArrayObtainStyledAttributes.getInt(index, 0);
                                }
                            } else {
                                this.FlutterError.RatingCompatApi19Impl = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                            }
                        } else {
                            this.FlutterError.RatingCompatStyle = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                        }
                    } else {
                        this.FlutterError.RatingCompatStarStyle = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    }
                } else {
                    this.FlutterError.MediaBrowserCompatSearchCallback = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.FlutterError;
        FlutterError();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void IsEnabledMessage(ConstraintWidget constraintWidget, boolean z) {
        androidx.constraintlayout.solver.widgets.Flow flow = this.FlutterError;
        int i = flow.RatingCompat;
        if (i > 0 || flow.RatingCompatStarStyle > 0) {
            if (z) {
                flow.IMediaControllerCallbackStubProxy = flow.RatingCompatStarStyle;
                flow.IMediaControllerCallbackStub = i;
            } else {
                flow.IMediaControllerCallbackStubProxy = i;
                flow.IMediaControllerCallbackStub = flow.RatingCompatStarStyle;
            }
        }
    }

    public void setFirstHorizontalBias(float f) {
        this.FlutterError.FlutterError = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.FlutterError.ColorUtils = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.FlutterError.IsEnabledMessage = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.FlutterError.IsEnabledMessageCompanion = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.FlutterError.MediaBrowserCompatMediaBrowserImplBase6 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.FlutterError.MediaBrowserCompatMediaBrowserImplBase2 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.FlutterError.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.FlutterError.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.FlutterError.MediaBrowserCompatMediaItem1 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.FlutterError.MediaBrowserCompatSearchCallback = i;
        requestLayout();
    }

    public void setPadding(int i) {
        androidx.constraintlayout.solver.widgets.Flow flow = this.FlutterError;
        flow.RatingCompat1 = i;
        flow.RatingCompatStyle = i;
        flow.MediaMetadataCompatBuilder = i;
        flow.RatingCompatApi19Impl = i;
        flow.RatingCompat = i;
        flow.RatingCompatStarStyle = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.FlutterError.RatingCompatApi19Impl = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        androidx.constraintlayout.solver.widgets.Flow flow = this.FlutterError;
        flow.RatingCompat1 = i;
        flow.IMediaControllerCallbackStubProxy = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        androidx.constraintlayout.solver.widgets.Flow flow = this.FlutterError;
        flow.MediaMetadataCompatBuilder = i;
        flow.IMediaControllerCallbackStub = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.FlutterError.RatingCompatStyle = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.FlutterError.MediaBrowserCompatServiceBinderWrapper = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.FlutterError.MediaBrowserCompatSearchResultReceiver = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.FlutterError.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.FlutterError.MediaBrowserCompatSubscriptionCallback = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.FlutterError.MediaDescriptionCompat1 = i;
        requestLayout();
    }
}
