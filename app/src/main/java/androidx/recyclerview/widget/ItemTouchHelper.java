package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.R;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ItemTouchHelper extends RecyclerView.ItemDecoration implements RecyclerView.OnChildAttachStateChangeListener {
    RecyclerView ArtificialStackFrames;
    long ColorUtilsCompanion;
    float CoroutineDebuggingKt;
    Callback FlutterError;
    int ICustomTabsCallback;
    Rect ICustomTabsCallbackDefault;
    VelocityTracker ICustomTabsCallbackStub;
    private ItemTouchHelperGestureListener ICustomTabsCallbackStubProxy;
    private float ICustomTabsService;
    private List<Integer> ICustomTabsServiceDefault;
    private List<RecyclerView.ViewHolder> ICustomTabsServiceStub;
    private int ICustomTabsServiceStubProxy;
    private float ICustomTabsService_Parcel;
    float IsEnabledMessageCompanion;
    float ToggleMessage;
    GestureDetectorCompat ToggleMessageCompanion;
    float WakelockPlusApi;
    float WakelockPlusApiCompanion;
    float _CREATION;
    final List<View> WakelockPlusApiCompanioncodec2 = new ArrayList();
    private final float[] IEngagementSignalsCallbackDefault = new float[2];
    RecyclerView.ViewHolder _BOUNDARY = null;
    int IsEnabledMessage = -1;
    private int ICustomTabsCallback_Parcel = 0;
    List<RecoverAnimation> WakelockPlusApiCodec = new ArrayList();
    final Runnable WakelockPlusApiCompanionExternalSyntheticLambda0 = new Runnable() { // from class: androidx.recyclerview.widget.ItemTouchHelper.1
        AnonymousClass1() {
        }

        /* JADX WARN: Removed duplicated region for block: B:82:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x00ca  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 305
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.AnonymousClass1.run():void");
        }
    };
    RecyclerView.ChildDrawingOrderCallback ColorUtils = null;
    View Messages_gKt = null;
    int WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
    private final RecyclerView.OnItemTouchListener IEngagementSignalsCallback = new RecyclerView.OnItemTouchListener() { // from class: androidx.recyclerview.widget.ItemTouchHelper.2
        AnonymousClass2() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final boolean ColorUtilsCompanion(RecyclerView recyclerView, MotionEvent motionEvent) {
            int iFindPointerIndex;
            ItemTouchHelper.this.ToggleMessageCompanion.FlutterError(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            RecoverAnimation recoverAnimation = null;
            if (actionMasked == 0) {
                ItemTouchHelper.this.IsEnabledMessage = motionEvent.getPointerId(0);
                ItemTouchHelper.this.WakelockPlusApiCompanion = motionEvent.getX();
                ItemTouchHelper.this.ToggleMessage = motionEvent.getY();
                ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
                VelocityTracker velocityTracker = itemTouchHelper.ICustomTabsCallbackStub;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                itemTouchHelper.ICustomTabsCallbackStub = VelocityTracker.obtain();
                if (ItemTouchHelper.this._BOUNDARY == null) {
                    ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                    if (!itemTouchHelper2.WakelockPlusApiCodec.isEmpty()) {
                        View viewFlutterError = itemTouchHelper2.FlutterError(motionEvent);
                        int size = itemTouchHelper2.WakelockPlusApiCodec.size() - 1;
                        while (true) {
                            if (size < 0) {
                                break;
                            }
                            RecoverAnimation recoverAnimation2 = itemTouchHelper2.WakelockPlusApiCodec.get(size);
                            if (recoverAnimation2.WakelockPlusApiCodec.itemView == viewFlutterError) {
                                recoverAnimation = recoverAnimation2;
                                break;
                            }
                            size--;
                        }
                    }
                    if (recoverAnimation != null) {
                        ItemTouchHelper.this.WakelockPlusApiCompanion -= recoverAnimation._BOUNDARY;
                        ItemTouchHelper.this.ToggleMessage -= recoverAnimation._CREATION;
                        ItemTouchHelper.this.FlutterError(recoverAnimation.WakelockPlusApiCodec, true);
                        if (ItemTouchHelper.this.WakelockPlusApiCompanioncodec2.remove(recoverAnimation.WakelockPlusApiCodec.itemView)) {
                            Callback callback = ItemTouchHelper.this.FlutterError;
                            RecyclerView recyclerView2 = ItemTouchHelper.this.ArtificialStackFrames;
                            Callback.ColorUtilsCompanion(recoverAnimation.WakelockPlusApiCodec);
                        }
                        ItemTouchHelper.this.ColorUtilsCompanion(recoverAnimation.WakelockPlusApiCodec, recoverAnimation.FlutterError);
                        ItemTouchHelper itemTouchHelper3 = ItemTouchHelper.this;
                        itemTouchHelper3.ColorUtils(motionEvent, itemTouchHelper3.ICustomTabsCallback, 0);
                    }
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                ItemTouchHelper.this.IsEnabledMessage = -1;
                ItemTouchHelper.this.ColorUtilsCompanion(null, 0);
            } else if (ItemTouchHelper.this.IsEnabledMessage != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(ItemTouchHelper.this.IsEnabledMessage)) >= 0) {
                ItemTouchHelper.this.ColorUtils(actionMasked, motionEvent, iFindPointerIndex);
            }
            if (ItemTouchHelper.this.ICustomTabsCallbackStub != null) {
                ItemTouchHelper.this.ICustomTabsCallbackStub.addMovement(motionEvent);
            }
            return ItemTouchHelper.this._BOUNDARY != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final void IsEnabledMessageCompanion(MotionEvent motionEvent) {
            ItemTouchHelper.this.ToggleMessageCompanion.FlutterError(motionEvent);
            if (ItemTouchHelper.this.ICustomTabsCallbackStub != null) {
                ItemTouchHelper.this.ICustomTabsCallbackStub.addMovement(motionEvent);
            }
            if (ItemTouchHelper.this.IsEnabledMessage == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(ItemTouchHelper.this.IsEnabledMessage);
            if (iFindPointerIndex >= 0) {
                ItemTouchHelper.this.ColorUtils(actionMasked, motionEvent, iFindPointerIndex);
            }
            RecyclerView.ViewHolder viewHolder = ItemTouchHelper.this._BOUNDARY;
            if (viewHolder == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
                        itemTouchHelper.ColorUtils(motionEvent, itemTouchHelper.ICustomTabsCallback, iFindPointerIndex);
                        ItemTouchHelper.this.FlutterError(viewHolder);
                        ItemTouchHelper.this.ArtificialStackFrames.removeCallbacks(ItemTouchHelper.this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                        ItemTouchHelper.this.WakelockPlusApiCompanionExternalSyntheticLambda0.run();
                        ItemTouchHelper.this.ArtificialStackFrames.invalidate();
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == ItemTouchHelper.this.IsEnabledMessage) {
                            ItemTouchHelper.this.IsEnabledMessage = motionEvent.getPointerId(actionIndex != 0 ? 0 : 1);
                            ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                            itemTouchHelper2.ColorUtils(motionEvent, itemTouchHelper2.ICustomTabsCallback, actionIndex);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (ItemTouchHelper.this.ICustomTabsCallbackStub != null) {
                    ItemTouchHelper.this.ICustomTabsCallbackStub.clear();
                }
            }
            ItemTouchHelper.this.ColorUtilsCompanion(null, 0);
            ItemTouchHelper.this.IsEnabledMessage = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final void IsEnabledMessageCompanion(boolean z) {
            if (z) {
                ItemTouchHelper.this.ColorUtilsCompanion(null, 0);
            }
        }
    };

    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class SimpleCallback extends Callback {
    }

    public interface ViewDropHandler {
        void prepareForDrop(View view, View view2, int i, int i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void ColorUtilsCompanion(View view) {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$1 */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        /* JADX WARN: Removed duplicated region for block: B:82:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x00ca  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 305
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.ItemTouchHelper.AnonymousClass1.run():void");
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$2 */
    class AnonymousClass2 implements RecyclerView.OnItemTouchListener {
        AnonymousClass2() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final boolean ColorUtilsCompanion(RecyclerView recyclerView, MotionEvent motionEvent) {
            int iFindPointerIndex;
            ItemTouchHelper.this.ToggleMessageCompanion.FlutterError(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            RecoverAnimation recoverAnimation = null;
            if (actionMasked == 0) {
                ItemTouchHelper.this.IsEnabledMessage = motionEvent.getPointerId(0);
                ItemTouchHelper.this.WakelockPlusApiCompanion = motionEvent.getX();
                ItemTouchHelper.this.ToggleMessage = motionEvent.getY();
                ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
                VelocityTracker velocityTracker = itemTouchHelper.ICustomTabsCallbackStub;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                itemTouchHelper.ICustomTabsCallbackStub = VelocityTracker.obtain();
                if (ItemTouchHelper.this._BOUNDARY == null) {
                    ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                    if (!itemTouchHelper2.WakelockPlusApiCodec.isEmpty()) {
                        View viewFlutterError = itemTouchHelper2.FlutterError(motionEvent);
                        int size = itemTouchHelper2.WakelockPlusApiCodec.size() - 1;
                        while (true) {
                            if (size < 0) {
                                break;
                            }
                            RecoverAnimation recoverAnimation2 = itemTouchHelper2.WakelockPlusApiCodec.get(size);
                            if (recoverAnimation2.WakelockPlusApiCodec.itemView == viewFlutterError) {
                                recoverAnimation = recoverAnimation2;
                                break;
                            }
                            size--;
                        }
                    }
                    if (recoverAnimation != null) {
                        ItemTouchHelper.this.WakelockPlusApiCompanion -= recoverAnimation._BOUNDARY;
                        ItemTouchHelper.this.ToggleMessage -= recoverAnimation._CREATION;
                        ItemTouchHelper.this.FlutterError(recoverAnimation.WakelockPlusApiCodec, true);
                        if (ItemTouchHelper.this.WakelockPlusApiCompanioncodec2.remove(recoverAnimation.WakelockPlusApiCodec.itemView)) {
                            Callback callback = ItemTouchHelper.this.FlutterError;
                            RecyclerView recyclerView2 = ItemTouchHelper.this.ArtificialStackFrames;
                            Callback.ColorUtilsCompanion(recoverAnimation.WakelockPlusApiCodec);
                        }
                        ItemTouchHelper.this.ColorUtilsCompanion(recoverAnimation.WakelockPlusApiCodec, recoverAnimation.FlutterError);
                        ItemTouchHelper itemTouchHelper3 = ItemTouchHelper.this;
                        itemTouchHelper3.ColorUtils(motionEvent, itemTouchHelper3.ICustomTabsCallback, 0);
                    }
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                ItemTouchHelper.this.IsEnabledMessage = -1;
                ItemTouchHelper.this.ColorUtilsCompanion(null, 0);
            } else if (ItemTouchHelper.this.IsEnabledMessage != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(ItemTouchHelper.this.IsEnabledMessage)) >= 0) {
                ItemTouchHelper.this.ColorUtils(actionMasked, motionEvent, iFindPointerIndex);
            }
            if (ItemTouchHelper.this.ICustomTabsCallbackStub != null) {
                ItemTouchHelper.this.ICustomTabsCallbackStub.addMovement(motionEvent);
            }
            return ItemTouchHelper.this._BOUNDARY != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final void IsEnabledMessageCompanion(MotionEvent motionEvent) {
            ItemTouchHelper.this.ToggleMessageCompanion.FlutterError(motionEvent);
            if (ItemTouchHelper.this.ICustomTabsCallbackStub != null) {
                ItemTouchHelper.this.ICustomTabsCallbackStub.addMovement(motionEvent);
            }
            if (ItemTouchHelper.this.IsEnabledMessage == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(ItemTouchHelper.this.IsEnabledMessage);
            if (iFindPointerIndex >= 0) {
                ItemTouchHelper.this.ColorUtils(actionMasked, motionEvent, iFindPointerIndex);
            }
            RecyclerView.ViewHolder viewHolder = ItemTouchHelper.this._BOUNDARY;
            if (viewHolder == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
                        itemTouchHelper.ColorUtils(motionEvent, itemTouchHelper.ICustomTabsCallback, iFindPointerIndex);
                        ItemTouchHelper.this.FlutterError(viewHolder);
                        ItemTouchHelper.this.ArtificialStackFrames.removeCallbacks(ItemTouchHelper.this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                        ItemTouchHelper.this.WakelockPlusApiCompanionExternalSyntheticLambda0.run();
                        ItemTouchHelper.this.ArtificialStackFrames.invalidate();
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == ItemTouchHelper.this.IsEnabledMessage) {
                            ItemTouchHelper.this.IsEnabledMessage = motionEvent.getPointerId(actionIndex != 0 ? 0 : 1);
                            ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                            itemTouchHelper2.ColorUtils(motionEvent, itemTouchHelper2.ICustomTabsCallback, actionIndex);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (ItemTouchHelper.this.ICustomTabsCallbackStub != null) {
                    ItemTouchHelper.this.ICustomTabsCallbackStub.clear();
                }
            }
            ItemTouchHelper.this.ColorUtilsCompanion(null, 0);
            ItemTouchHelper.this.IsEnabledMessage = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public final void IsEnabledMessageCompanion(boolean z) {
            if (z) {
                ItemTouchHelper.this.ColorUtilsCompanion(null, 0);
            }
        }
    }

    public ItemTouchHelper(Callback callback) {
        this.FlutterError = callback;
    }

    private static boolean ColorUtils(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    private void IsEnabledMessageCompanion(float[] fArr) {
        if ((this.ICustomTabsCallback & 12) != 0) {
            fArr[0] = (this._CREATION + this.IsEnabledMessageCompanion) - this._BOUNDARY.itemView.getLeft();
        } else {
            fArr[0] = this._BOUNDARY.itemView.getTranslationX();
        }
        if ((this.ICustomTabsCallback & 3) != 0) {
            fArr[1] = (this.CoroutineDebuggingKt + this.WakelockPlusApi) - this._BOUNDARY.itemView.getTop();
            return;
        }
        fArr[1] = this._BOUNDARY.itemView.getTranslationY();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        boolean z = false;
        if (this._BOUNDARY != null) {
            IsEnabledMessageCompanion(this.IEngagementSignalsCallbackDefault);
            float[] fArr = this.IEngagementSignalsCallbackDefault;
            float f = fArr[0];
            float f2 = fArr[1];
        }
        RecyclerView.ViewHolder viewHolder = this._BOUNDARY;
        List<RecoverAnimation> list = this.WakelockPlusApiCodec;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            RecoverAnimation recoverAnimation = list.get(i);
            int iSave = canvas.save();
            RecyclerView.ViewHolder viewHolder2 = recoverAnimation.WakelockPlusApiCodec;
            float f3 = recoverAnimation._BOUNDARY;
            float f4 = recoverAnimation._CREATION;
            int i2 = recoverAnimation.FlutterError;
            Callback.ColorUtils(viewHolder2);
            canvas.restoreToCount(iSave);
        }
        if (viewHolder != null) {
            int iSave2 = canvas.save();
            Callback.ColorUtils(viewHolder);
            canvas.restoreToCount(iSave2);
        }
        for (int i3 = size - 1; i3 >= 0; i3--) {
            RecoverAnimation recoverAnimation2 = list.get(i3);
            if (recoverAnimation2.ToggleMessageCompanion && !recoverAnimation2.WakelockPlusApiCompanion) {
                list.remove(i3);
            } else if (!recoverAnimation2.ToggleMessageCompanion) {
                z = true;
            }
        }
        if (z) {
            recyclerView.invalidate();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        float f;
        float f2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
        if (this._BOUNDARY != null) {
            IsEnabledMessageCompanion(this.IEngagementSignalsCallbackDefault);
            float[] fArr = this.IEngagementSignalsCallbackDefault;
            f = fArr[0];
            f2 = fArr[1];
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        RecyclerView.ViewHolder viewHolder = this._BOUNDARY;
        List<RecoverAnimation> list = this.WakelockPlusApiCodec;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            RecoverAnimation recoverAnimation = list.get(i);
            float f3 = recoverAnimation.Messages_gKt;
            float f4 = recoverAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1;
            recoverAnimation._BOUNDARY = f3 == f4 ? recoverAnimation.WakelockPlusApiCodec.itemView.getTranslationX() : f3 + (recoverAnimation.ToggleMessage * (f4 - f3));
            float f5 = recoverAnimation.WakelockPlusApiCompanioncodec2;
            float f6 = recoverAnimation.WakelockPlusApiCompanionExternalSyntheticLambda0;
            recoverAnimation._CREATION = f5 == f6 ? recoverAnimation.WakelockPlusApiCodec.itemView.getTranslationY() : f5 + (recoverAnimation.ToggleMessage * (f6 - f5));
            int iSave = canvas.save();
            RecyclerView.ViewHolder viewHolder2 = recoverAnimation.WakelockPlusApiCodec;
            float f7 = recoverAnimation._BOUNDARY;
            float f8 = recoverAnimation._CREATION;
            int i2 = recoverAnimation.FlutterError;
            Callback.IsEnabledMessage(recyclerView, viewHolder2, f7, f8, false);
            canvas.restoreToCount(iSave);
        }
        if (viewHolder != null) {
            int iSave2 = canvas.save();
            Callback.IsEnabledMessage(recyclerView, viewHolder, f, f2, true);
            canvas.restoreToCount(iSave2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void ColorUtilsCompanion(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        boolean z;
        RecyclerView.ViewHolder viewHolder2;
        float fSignum;
        float fSignum2;
        if (viewHolder == this._BOUNDARY && i == this.ICustomTabsCallback_Parcel) {
            return;
        }
        this.ColorUtilsCompanion = Long.MIN_VALUE;
        int i3 = this.ICustomTabsCallback_Parcel;
        FlutterError(viewHolder, true);
        this.ICustomTabsCallback_Parcel = i;
        if (i == 2) {
            if (viewHolder == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.Messages_gKt = viewHolder.itemView;
        }
        RecyclerView.ViewHolder viewHolder3 = this._BOUNDARY;
        boolean z2 = false;
        if (viewHolder3 != null) {
            if (viewHolder3.itemView.getParent() != null) {
                int iColorUtils = i3 == 2 ? 0 : ColorUtils(viewHolder3);
                VelocityTracker velocityTracker = this.ICustomTabsCallbackStub;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.ICustomTabsCallbackStub = null;
                }
                if (iColorUtils == 1 || iColorUtils == 2) {
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.WakelockPlusApi) * this.ArtificialStackFrames.getHeight();
                } else if (iColorUtils == 4 || iColorUtils == 8 || iColorUtils == 16 || iColorUtils == 32) {
                    fSignum2 = 0.0f;
                    fSignum = Math.signum(this.IsEnabledMessageCompanion) * this.ArtificialStackFrames.getWidth();
                } else {
                    fSignum = 0.0f;
                    fSignum2 = 0.0f;
                }
                int i4 = i3 == 2 ? 8 : iColorUtils > 0 ? 2 : 4;
                IsEnabledMessageCompanion(this.IEngagementSignalsCallbackDefault);
                float[] fArr = this.IEngagementSignalsCallbackDefault;
                i2 = 0;
                AnonymousClass3 anonymousClass3 = new RecoverAnimation(viewHolder3, i4, i3, fArr[0], fArr[1], fSignum, fSignum2) { // from class: androidx.recyclerview.widget.ItemTouchHelper.3
                    final /* synthetic */ RecyclerView.ViewHolder ColorUtils;
                    final /* synthetic */ int IsEnabledMessageCompanion;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass3(RecyclerView.ViewHolder viewHolder32, int i42, int i32, float f, float f2, float fSignum3, float fSignum22, int iColorUtils2, RecyclerView.ViewHolder viewHolder322) {
                        super(viewHolder322, i42, i32, f, f2, fSignum3, fSignum22);
                        i = iColorUtils2;
                        viewHolder = viewHolder322;
                    }

                    @Override // androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (this.WakelockPlusApi) {
                            return;
                        }
                        if (i <= 0) {
                            Callback callback = ItemTouchHelper.this.FlutterError;
                            RecyclerView recyclerView = ItemTouchHelper.this.ArtificialStackFrames;
                            Callback.ColorUtilsCompanion(viewHolder);
                        } else {
                            ItemTouchHelper.this.WakelockPlusApiCompanioncodec2.add(viewHolder.itemView);
                            this.WakelockPlusApiCompanion = true;
                            int i5 = i;
                            if (i5 > 0) {
                                ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
                                itemTouchHelper.ArtificialStackFrames.post(new Runnable() { // from class: androidx.recyclerview.widget.ItemTouchHelper.4
                                    final /* synthetic */ RecoverAnimation ColorUtilsCompanion;
                                    final /* synthetic */ int IsEnabledMessage;

                                    AnonymousClass4(RecoverAnimation this, int i52) {
                                        recoverAnimation = this;
                                        i = i52;
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (ItemTouchHelper.this.ArtificialStackFrames == null || !ItemTouchHelper.this.ArtificialStackFrames.isAttachedToWindow() || recoverAnimation.WakelockPlusApi || recoverAnimation.WakelockPlusApiCodec.getAbsoluteAdapterPosition() == -1) {
                                            return;
                                        }
                                        RecyclerView.ItemAnimator itemAnimator = ItemTouchHelper.this.ArtificialStackFrames.getItemAnimator();
                                        if (itemAnimator == null || !itemAnimator.isRunning(null)) {
                                            ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                                            int size = itemTouchHelper2.WakelockPlusApiCodec.size();
                                            for (int i6 = 0; i6 < size; i6++) {
                                                if (itemTouchHelper2.WakelockPlusApiCodec.get(i6).ToggleMessageCompanion) {
                                                }
                                            }
                                            ItemTouchHelper.this.FlutterError.IsEnabledMessageCompanion(recoverAnimation.WakelockPlusApiCodec);
                                            return;
                                        }
                                        ItemTouchHelper.this.ArtificialStackFrames.post(this);
                                    }
                                });
                            }
                        }
                        if (ItemTouchHelper.this.Messages_gKt == viewHolder.itemView) {
                            ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                            if (viewHolder.itemView == itemTouchHelper2.Messages_gKt) {
                                itemTouchHelper2.Messages_gKt = null;
                                if (itemTouchHelper2.ColorUtils != null) {
                                    itemTouchHelper2.ArtificialStackFrames.setChildDrawingOrderCallback(null);
                                }
                            }
                        }
                    }
                };
                anonymousClass3.ArtificialStackFrames.setDuration(Callback.FlutterError(this.ArtificialStackFrames, i42));
                this.WakelockPlusApiCodec.add(anonymousClass3);
                anonymousClass3.WakelockPlusApiCodec.setIsRecyclable(false);
                anonymousClass3.ArtificialStackFrames.start();
                viewHolder2 = null;
                z2 = true;
            } else {
                i2 = 0;
                if (viewHolder322.itemView == this.Messages_gKt) {
                    viewHolder2 = null;
                    this.Messages_gKt = null;
                    if (this.ColorUtils != null) {
                        this.ArtificialStackFrames.setChildDrawingOrderCallback(null);
                    }
                } else {
                    viewHolder2 = null;
                }
                Callback.ColorUtilsCompanion(viewHolder322);
                z2 = false;
            }
            this._BOUNDARY = viewHolder2;
        } else {
            i2 = 0;
        }
        if (viewHolder != null) {
            Callback callback = this.FlutterError;
            RecyclerView recyclerView = this.ArtificialStackFrames;
            z = true;
            this.ICustomTabsCallback = (Callback.IsEnabledMessageCompanion(callback.IsEnabledMessage(recyclerView, viewHolder), ViewCompat.WakelockPlusApiCompanioncodec2(recyclerView)) & ((1 << ((i * 8) + 8)) - 1)) >> (this.ICustomTabsCallback_Parcel * 8);
            this._CREATION = viewHolder.itemView.getLeft();
            this.CoroutineDebuggingKt = viewHolder.itemView.getTop();
            this._BOUNDARY = viewHolder;
            if (i == 2) {
                viewHolder.itemView.performHapticFeedback(i2);
            }
        } else {
            z = true;
        }
        ViewParent parent = this.ArtificialStackFrames.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(this._BOUNDARY != null ? z : i2);
        }
        if (!z2) {
            this.ArtificialStackFrames.getLayoutManager().requestSimpleAnimationsInNextLayout();
        }
        this.FlutterError.ColorUtilsCompanion(this._BOUNDARY, this.ICustomTabsCallback_Parcel);
        this.ArtificialStackFrames.invalidate();
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$3 */
    class AnonymousClass3 extends RecoverAnimation {
        final /* synthetic */ RecyclerView.ViewHolder ColorUtils;
        final /* synthetic */ int IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(RecyclerView.ViewHolder viewHolder322, int i42, int i32, float f, float f2, float fSignum3, float fSignum22, int iColorUtils2, RecyclerView.ViewHolder viewHolder3222) {
            super(viewHolder3222, i42, i32, f, f2, fSignum3, fSignum22);
            i = iColorUtils2;
            viewHolder = viewHolder3222;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.WakelockPlusApi) {
                return;
            }
            if (i <= 0) {
                Callback callback = ItemTouchHelper.this.FlutterError;
                RecyclerView recyclerView = ItemTouchHelper.this.ArtificialStackFrames;
                Callback.ColorUtilsCompanion(viewHolder);
            } else {
                ItemTouchHelper.this.WakelockPlusApiCompanioncodec2.add(viewHolder.itemView);
                this.WakelockPlusApiCompanion = true;
                int i52 = i;
                if (i52 > 0) {
                    ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
                    itemTouchHelper.ArtificialStackFrames.post(new Runnable() { // from class: androidx.recyclerview.widget.ItemTouchHelper.4
                        final /* synthetic */ RecoverAnimation ColorUtilsCompanion;
                        final /* synthetic */ int IsEnabledMessage;

                        AnonymousClass4(RecoverAnimation this, int i522) {
                            recoverAnimation = this;
                            i = i522;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (ItemTouchHelper.this.ArtificialStackFrames == null || !ItemTouchHelper.this.ArtificialStackFrames.isAttachedToWindow() || recoverAnimation.WakelockPlusApi || recoverAnimation.WakelockPlusApiCodec.getAbsoluteAdapterPosition() == -1) {
                                return;
                            }
                            RecyclerView.ItemAnimator itemAnimator = ItemTouchHelper.this.ArtificialStackFrames.getItemAnimator();
                            if (itemAnimator == null || !itemAnimator.isRunning(null)) {
                                ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                                int size = itemTouchHelper2.WakelockPlusApiCodec.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    if (itemTouchHelper2.WakelockPlusApiCodec.get(i6).ToggleMessageCompanion) {
                                    }
                                }
                                ItemTouchHelper.this.FlutterError.IsEnabledMessageCompanion(recoverAnimation.WakelockPlusApiCodec);
                                return;
                            }
                            ItemTouchHelper.this.ArtificialStackFrames.post(this);
                        }
                    });
                }
            }
            if (ItemTouchHelper.this.Messages_gKt == viewHolder.itemView) {
                ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                if (viewHolder.itemView == itemTouchHelper2.Messages_gKt) {
                    itemTouchHelper2.Messages_gKt = null;
                    if (itemTouchHelper2.ColorUtils != null) {
                        itemTouchHelper2.ArtificialStackFrames.setChildDrawingOrderCallback(null);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$4 */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ RecoverAnimation ColorUtilsCompanion;
        final /* synthetic */ int IsEnabledMessage;

        AnonymousClass4(RecoverAnimation this, int i522) {
            recoverAnimation = this;
            i = i522;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ItemTouchHelper.this.ArtificialStackFrames == null || !ItemTouchHelper.this.ArtificialStackFrames.isAttachedToWindow() || recoverAnimation.WakelockPlusApi || recoverAnimation.WakelockPlusApiCodec.getAbsoluteAdapterPosition() == -1) {
                return;
            }
            RecyclerView.ItemAnimator itemAnimator = ItemTouchHelper.this.ArtificialStackFrames.getItemAnimator();
            if (itemAnimator == null || !itemAnimator.isRunning(null)) {
                ItemTouchHelper itemTouchHelper2 = ItemTouchHelper.this;
                int size = itemTouchHelper2.WakelockPlusApiCodec.size();
                for (int i6 = 0; i6 < size; i6++) {
                    if (itemTouchHelper2.WakelockPlusApiCodec.get(i6).ToggleMessageCompanion) {
                    }
                }
                ItemTouchHelper.this.FlutterError.IsEnabledMessageCompanion(recoverAnimation.WakelockPlusApiCodec);
                return;
            }
            ItemTouchHelper.this.ArtificialStackFrames.post(this);
        }
    }

    final void FlutterError(RecyclerView.ViewHolder viewHolder) {
        int i;
        int i2;
        if (!this.ArtificialStackFrames.isLayoutRequested() && this.ICustomTabsCallback_Parcel == 2) {
            int i3 = (int) (this._CREATION + this.IsEnabledMessageCompanion);
            int i4 = (int) (this.CoroutineDebuggingKt + this.WakelockPlusApi);
            if (Math.abs(i4 - viewHolder.itemView.getTop()) >= viewHolder.itemView.getHeight() * 0.5f || Math.abs(i3 - viewHolder.itemView.getLeft()) >= viewHolder.itemView.getWidth() * 0.5f) {
                List<RecyclerView.ViewHolder> list = this.ICustomTabsServiceStub;
                if (list == null) {
                    this.ICustomTabsServiceStub = new ArrayList();
                    this.ICustomTabsServiceDefault = new ArrayList();
                } else {
                    list.clear();
                    this.ICustomTabsServiceDefault.clear();
                }
                int iRound = Math.round(this._CREATION + this.IsEnabledMessageCompanion);
                int iRound2 = Math.round(this.CoroutineDebuggingKt + this.WakelockPlusApi);
                int width = viewHolder.itemView.getWidth() + iRound;
                int height = viewHolder.itemView.getHeight() + iRound2;
                int i5 = (iRound + width) / 2;
                int i6 = (iRound2 + height) / 2;
                RecyclerView.LayoutManager layoutManager = this.ArtificialStackFrames.getLayoutManager();
                int childCount = layoutManager.getChildCount();
                int i7 = 0;
                while (i7 < childCount) {
                    View childAt = layoutManager.getChildAt(i7);
                    if (childAt == viewHolder.itemView || childAt.getBottom() < iRound2 || childAt.getTop() > height || childAt.getRight() < iRound || childAt.getLeft() > width) {
                        i = iRound;
                        i2 = iRound2;
                    } else {
                        RecyclerView.ViewHolder childViewHolder = this.ArtificialStackFrames.getChildViewHolder(childAt);
                        int iAbs = Math.abs(i5 - ((childAt.getLeft() + childAt.getRight()) / 2));
                        int iAbs2 = Math.abs(i6 - ((childAt.getTop() + childAt.getBottom()) / 2));
                        int i8 = (iAbs * iAbs) + (iAbs2 * iAbs2);
                        int size = this.ICustomTabsServiceStub.size();
                        i = iRound;
                        i2 = iRound2;
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < size) {
                            int i11 = size;
                            if (i8 <= this.ICustomTabsServiceDefault.get(i9).intValue()) {
                                break;
                            }
                            i10++;
                            i9++;
                            size = i11;
                        }
                        this.ICustomTabsServiceStub.add(i10, childViewHolder);
                        this.ICustomTabsServiceDefault.add(i10, Integer.valueOf(i8));
                    }
                    i7++;
                    iRound = i;
                    iRound2 = i2;
                }
                List<RecyclerView.ViewHolder> list2 = this.ICustomTabsServiceStub;
                if (list2.size() == 0) {
                    return;
                }
                RecyclerView.ViewHolder viewHolderFlutterError = Callback.FlutterError(viewHolder, list2, i3, i4);
                if (viewHolderFlutterError == null) {
                    this.ICustomTabsServiceStub.clear();
                    this.ICustomTabsServiceDefault.clear();
                    return;
                }
                int absoluteAdapterPosition = viewHolderFlutterError.getAbsoluteAdapterPosition();
                viewHolder.getAbsoluteAdapterPosition();
                if (this.FlutterError.ColorUtilsCompanion(this.ArtificialStackFrames, viewHolder, viewHolderFlutterError)) {
                    Callback.ColorUtilsCompanion(this.ArtificialStackFrames, viewHolder, viewHolderFlutterError, absoluteAdapterPosition, i3, i4);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void ColorUtils(View view) {
        if (view == this.Messages_gKt) {
            this.Messages_gKt = null;
            if (this.ColorUtils != null) {
                this.ArtificialStackFrames.setChildDrawingOrderCallback(null);
            }
        }
        RecyclerView.ViewHolder childViewHolder = this.ArtificialStackFrames.getChildViewHolder(view);
        if (childViewHolder == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolder = this._BOUNDARY;
        if (viewHolder != null && childViewHolder == viewHolder) {
            ColorUtilsCompanion(null, 0);
            return;
        }
        FlutterError(childViewHolder, false);
        if (this.WakelockPlusApiCompanioncodec2.remove(childViewHolder.itemView)) {
            Callback.ColorUtilsCompanion(childViewHolder);
        }
    }

    final void FlutterError(RecyclerView.ViewHolder viewHolder, boolean z) {
        for (int size = this.WakelockPlusApiCodec.size() - 1; size >= 0; size--) {
            RecoverAnimation recoverAnimation = this.WakelockPlusApiCodec.get(size);
            if (recoverAnimation.WakelockPlusApiCodec == viewHolder) {
                recoverAnimation.WakelockPlusApi |= z;
                if (!recoverAnimation.ToggleMessageCompanion) {
                    recoverAnimation.ArtificialStackFrames.cancel();
                }
                this.WakelockPlusApiCodec.remove(size);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.setEmpty();
    }

    final void ColorUtils(int i, MotionEvent motionEvent, int i2) {
        View viewFlutterError;
        if (this._BOUNDARY == null && i == 2 && this.ICustomTabsCallback_Parcel != 2 && this.FlutterError.FlutterError() && this.ArtificialStackFrames.getScrollState() != 1) {
            RecyclerView.LayoutManager layoutManager = this.ArtificialStackFrames.getLayoutManager();
            int i3 = this.IsEnabledMessage;
            RecyclerView.ViewHolder childViewHolder = null;
            if (i3 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i3);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = this.WakelockPlusApiCompanion;
                float y = motionEvent.getY(iFindPointerIndex);
                float f2 = this.ToggleMessage;
                float fAbs = Math.abs(x2 - f);
                float fAbs2 = Math.abs(y - f2);
                float f3 = this.ICustomTabsServiceStubProxy;
                if ((fAbs >= f3 || fAbs2 >= f3) && ((fAbs <= fAbs2 || !layoutManager.canScrollHorizontally()) && ((fAbs2 <= fAbs || !layoutManager.canScrollVertically()) && (viewFlutterError = FlutterError(motionEvent)) != null))) {
                    childViewHolder = this.ArtificialStackFrames.getChildViewHolder(viewFlutterError);
                }
            }
            if (childViewHolder == null) {
                return;
            }
            Callback callback = this.FlutterError;
            RecyclerView recyclerView = this.ArtificialStackFrames;
            int iIsEnabledMessageCompanion = (Callback.IsEnabledMessageCompanion(callback.IsEnabledMessage(recyclerView, childViewHolder), ViewCompat.WakelockPlusApiCompanioncodec2(recyclerView)) & 65280) >> 8;
            if (iIsEnabledMessageCompanion == 0) {
                return;
            }
            float x3 = motionEvent.getX(i2);
            float y2 = motionEvent.getY(i2);
            float f4 = x3 - this.WakelockPlusApiCompanion;
            float f5 = y2 - this.ToggleMessage;
            float fAbs3 = Math.abs(f4);
            float fAbs4 = Math.abs(f5);
            float f6 = this.ICustomTabsServiceStubProxy;
            if (fAbs3 >= f6 || fAbs4 >= f6) {
                if (fAbs3 > fAbs4) {
                    if (f4 < 0.0f && (iIsEnabledMessageCompanion & 4) == 0) {
                        return;
                    }
                    if (f4 > 0.0f && (iIsEnabledMessageCompanion & 8) == 0) {
                        return;
                    }
                } else {
                    if (f5 < 0.0f && (iIsEnabledMessageCompanion & 1) == 0) {
                        return;
                    }
                    if (f5 > 0.0f && (iIsEnabledMessageCompanion & 2) == 0) {
                        return;
                    }
                }
                this.WakelockPlusApi = 0.0f;
                this.IsEnabledMessageCompanion = 0.0f;
                this.IsEnabledMessage = motionEvent.getPointerId(0);
                ColorUtilsCompanion(childViewHolder, 1);
            }
        }
    }

    final View FlutterError(MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.ViewHolder viewHolder = this._BOUNDARY;
        if (viewHolder != null) {
            View view = viewHolder.itemView;
            if (ColorUtils(view, x2, y, this._CREATION + this.IsEnabledMessageCompanion, this.CoroutineDebuggingKt + this.WakelockPlusApi)) {
                return view;
            }
        }
        for (int size = this.WakelockPlusApiCodec.size() - 1; size >= 0; size--) {
            RecoverAnimation recoverAnimation = this.WakelockPlusApiCodec.get(size);
            View view2 = recoverAnimation.WakelockPlusApiCodec.itemView;
            if (ColorUtils(view2, x2, y, recoverAnimation._BOUNDARY, recoverAnimation._CREATION)) {
                return view2;
            }
        }
        return this.ArtificialStackFrames.findChildViewUnder(x2, y);
    }

    final void ColorUtils(MotionEvent motionEvent, int i, int i2) {
        float x2 = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x2 - this.WakelockPlusApiCompanion;
        this.IsEnabledMessageCompanion = f;
        this.WakelockPlusApi = y - this.ToggleMessage;
        if ((i & 4) == 0) {
            this.IsEnabledMessageCompanion = Math.max(0.0f, f);
        }
        if ((i & 8) == 0) {
            this.IsEnabledMessageCompanion = Math.min(0.0f, this.IsEnabledMessageCompanion);
        }
        if ((i & 1) == 0) {
            this.WakelockPlusApi = Math.max(0.0f, this.WakelockPlusApi);
        }
        if ((i & 2) == 0) {
            this.WakelockPlusApi = Math.min(0.0f, this.WakelockPlusApi);
        }
    }

    private int ColorUtils(RecyclerView.ViewHolder viewHolder) {
        if (this.ICustomTabsCallback_Parcel == 2) {
            return 0;
        }
        int iIsEnabledMessage = this.FlutterError.IsEnabledMessage(this.ArtificialStackFrames, viewHolder);
        int iIsEnabledMessageCompanion = (Callback.IsEnabledMessageCompanion(iIsEnabledMessage, ViewCompat.WakelockPlusApiCompanioncodec2(this.ArtificialStackFrames)) & 65280) >> 8;
        if (iIsEnabledMessageCompanion == 0) {
            return 0;
        }
        int i = (iIsEnabledMessage & 65280) >> 8;
        if (Math.abs(this.IsEnabledMessageCompanion) > Math.abs(this.WakelockPlusApi)) {
            int iFlutterError = FlutterError(iIsEnabledMessageCompanion);
            if (iFlutterError > 0) {
                return (i & iFlutterError) == 0 ? Callback.FlutterError(iFlutterError, ViewCompat.WakelockPlusApiCompanioncodec2(this.ArtificialStackFrames)) : iFlutterError;
            }
            int iColorUtils = ColorUtils(iIsEnabledMessageCompanion);
            if (iColorUtils > 0) {
                return iColorUtils;
            }
        } else {
            int iColorUtils2 = ColorUtils(iIsEnabledMessageCompanion);
            if (iColorUtils2 > 0) {
                return iColorUtils2;
            }
            int iFlutterError2 = FlutterError(iIsEnabledMessageCompanion);
            if (iFlutterError2 > 0) {
                return (i & iFlutterError2) == 0 ? Callback.FlutterError(iFlutterError2, ViewCompat.WakelockPlusApiCompanioncodec2(this.ArtificialStackFrames)) : iFlutterError2;
            }
        }
        return 0;
    }

    private int FlutterError(int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.IsEnabledMessageCompanion > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.ICustomTabsCallbackStub;
        if (velocityTracker != null && this.IsEnabledMessage >= 0) {
            velocityTracker.computeCurrentVelocity(1000, Callback.ColorUtils(this.ICustomTabsService));
            float xVelocity = this.ICustomTabsCallbackStub.getXVelocity(this.IsEnabledMessage);
            float yVelocity = this.ICustomTabsCallbackStub.getYVelocity(this.IsEnabledMessage);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && fAbs >= Callback.FlutterError(this.ICustomTabsService_Parcel) && fAbs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float width = this.ArtificialStackFrames.getWidth();
        if ((i & i2) == 0 || Math.abs(this.IsEnabledMessageCompanion) <= width * 0.5f) {
            return 0;
        }
        return i2;
    }

    private int ColorUtils(int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.WakelockPlusApi > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.ICustomTabsCallbackStub;
        if (velocityTracker != null && this.IsEnabledMessage >= 0) {
            velocityTracker.computeCurrentVelocity(1000, Callback.ColorUtils(this.ICustomTabsService));
            float xVelocity = this.ICustomTabsCallbackStub.getXVelocity(this.IsEnabledMessage);
            float yVelocity = this.ICustomTabsCallbackStub.getYVelocity(this.IsEnabledMessage);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && fAbs >= Callback.FlutterError(this.ICustomTabsService_Parcel) && fAbs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float height = this.ArtificialStackFrames.getHeight();
        if ((i & i2) == 0 || Math.abs(this.WakelockPlusApi) <= height * 0.5f) {
            return 0;
        }
        return i2;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$5 */
    class AnonymousClass5 implements RecyclerView.ChildDrawingOrderCallback {
        final /* synthetic */ ItemTouchHelper IsEnabledMessage;

        @Override // androidx.recyclerview.widget.RecyclerView.ChildDrawingOrderCallback
        public final int IsEnabledMessageCompanion(int i, int i2) {
            if (this.IsEnabledMessage.Messages_gKt == null) {
                return i2;
            }
            int iIndexOfChild = this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (iIndexOfChild == -1) {
                iIndexOfChild = this.IsEnabledMessage.ArtificialStackFrames.indexOfChild(this.IsEnabledMessage.Messages_gKt);
                this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1 = iIndexOfChild;
            }
            return i2 == i + (-1) ? iIndexOfChild : i2 >= iIndexOfChild ? i2 + 1 : i2;
        }
    }

    public static abstract class Callback {
        private static final Interpolator ColorUtils = new Interpolator() { // from class: androidx.recyclerview.widget.ItemTouchHelper.Callback.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }

            AnonymousClass1() {
            }
        };
        private static final Interpolator ColorUtilsCompanion = new Interpolator() { // from class: androidx.recyclerview.widget.ItemTouchHelper.Callback.2
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }

            AnonymousClass2() {
            }
        };
        private int FlutterError = -1;

        public static float ColorUtils(float f) {
            return f;
        }

        public static float FlutterError(float f) {
            return f;
        }

        public static int FlutterError(int i, int i2) {
            int i3;
            int i4 = i & 789516;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 << 2;
            } else {
                int i6 = i4 << 1;
                i5 |= (-789517) & i6;
                i3 = (i6 & 789516) << 2;
            }
            return i5 | i3;
        }

        public static int IsEnabledMessageCompanion(int i, int i2) {
            int i3;
            int i4 = i & 3158064;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (~i4);
            if (i2 == 0) {
                i3 = i4 >> 2;
            } else {
                int i6 = i4 >> 1;
                i5 |= (-3158065) & i6;
                i3 = (i6 & 3158064) >> 2;
            }
            return i5 | i3;
        }

        public abstract boolean ColorUtilsCompanion(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2);

        public boolean FlutterError() {
            return true;
        }

        public abstract int IsEnabledMessage(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder);

        public abstract void IsEnabledMessageCompanion(RecyclerView.ViewHolder viewHolder);

        /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$Callback$1 */
        class AnonymousClass1 implements Interpolator {
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }

            AnonymousClass1() {
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$Callback$2 */
        class AnonymousClass2 implements Interpolator {
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }

            AnonymousClass2() {
            }
        }

        public static RecyclerView.ViewHolder FlutterError(RecyclerView.ViewHolder viewHolder, List<RecyclerView.ViewHolder> list, int i, int i2) {
            int bottom;
            int iAbs;
            int top;
            int iAbs2;
            int left;
            int iAbs3;
            int right;
            int iAbs4;
            int width = viewHolder.itemView.getWidth();
            int height = viewHolder.itemView.getHeight();
            int left2 = i - viewHolder.itemView.getLeft();
            int top2 = i2 - viewHolder.itemView.getTop();
            int size = list.size();
            RecyclerView.ViewHolder viewHolder2 = null;
            int i3 = -1;
            for (int i4 = 0; i4 < size; i4++) {
                RecyclerView.ViewHolder viewHolder3 = list.get(i4);
                if (left2 > 0 && (right = viewHolder3.itemView.getRight() - (i + width)) < 0 && viewHolder3.itemView.getRight() > viewHolder.itemView.getRight() && (iAbs4 = Math.abs(right)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = iAbs4;
                }
                if (left2 < 0 && (left = viewHolder3.itemView.getLeft() - i) > 0 && viewHolder3.itemView.getLeft() < viewHolder.itemView.getLeft() && (iAbs3 = Math.abs(left)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = iAbs3;
                }
                if (top2 < 0 && (top = viewHolder3.itemView.getTop() - i2) > 0 && viewHolder3.itemView.getTop() < viewHolder.itemView.getTop() && (iAbs2 = Math.abs(top)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = iAbs2;
                }
                if (top2 > 0 && (bottom = viewHolder3.itemView.getBottom() - (i2 + height)) < 0 && viewHolder3.itemView.getBottom() > viewHolder.itemView.getBottom() && (iAbs = Math.abs(bottom)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = iAbs;
                }
            }
            return viewHolder2;
        }

        public void ColorUtilsCompanion(RecyclerView.ViewHolder viewHolder, int i) {
            if (viewHolder != null) {
                ItemTouchUIUtil itemTouchUIUtil = ItemTouchUIUtilImpl.FlutterError;
                View view = viewHolder.itemView;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void ColorUtilsCompanion(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof ViewDropHandler) {
                ((ViewDropHandler) layoutManager).prepareForDrop(viewHolder.itemView, viewHolder2.itemView, i2, i3);
                return;
            }
            if (layoutManager.canScrollHorizontally()) {
                if (layoutManager.getDecoratedLeft(viewHolder2.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.scrollToPosition(i);
                }
                if (layoutManager.getDecoratedRight(viewHolder2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.scrollToPosition(i);
                }
            }
            if (layoutManager.canScrollVertically()) {
                if (layoutManager.getDecoratedTop(viewHolder2.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.scrollToPosition(i);
                }
                if (layoutManager.getDecoratedBottom(viewHolder2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.scrollToPosition(i);
                }
            }
        }

        public static void ColorUtilsCompanion(RecyclerView.ViewHolder viewHolder) {
            ItemTouchUIUtilImpl.FlutterError.IsEnabledMessageCompanion(viewHolder.itemView);
        }

        public static void IsEnabledMessage(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, boolean z) {
            ItemTouchUIUtilImpl.FlutterError.FlutterError(recyclerView, viewHolder.itemView, f, f2, z);
        }

        public static void ColorUtils(RecyclerView.ViewHolder viewHolder) {
            ItemTouchUIUtil itemTouchUIUtil = ItemTouchUIUtilImpl.FlutterError;
            View view = viewHolder.itemView;
        }

        public static long FlutterError(RecyclerView recyclerView, int i) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                return i == 8 ? 200L : 250L;
            }
            if (i == 8) {
                return itemAnimator.getMoveDuration();
            }
            return itemAnimator.getRemoveDuration();
        }

        public final int FlutterError(RecyclerView recyclerView, int i, int i2, long j) {
            if (this.FlutterError == -1) {
                this.FlutterError = recyclerView.getResources().getDimensionPixelSize(R.dimen.IsEnabledMessageCompanion);
            }
            int iSignum = (int) (((int) (((int) Math.signum(i2)) * this.FlutterError * ColorUtilsCompanion.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)))) * ColorUtils.getInterpolation(j <= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS ? j / 2000.0f : 1.0f));
            return iSignum == 0 ? i2 > 0 ? 1 : -1 : iSignum;
        }
    }

    class ItemTouchHelperGestureListener extends GestureDetector.SimpleOnGestureListener {
        boolean FlutterError = true;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        ItemTouchHelperGestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View viewFlutterError;
            RecyclerView.ViewHolder childViewHolder;
            if (!this.FlutterError || (viewFlutterError = ItemTouchHelper.this.FlutterError(motionEvent)) == null || (childViewHolder = ItemTouchHelper.this.ArtificialStackFrames.getChildViewHolder(viewFlutterError)) == null) {
                return;
            }
            Callback callback = ItemTouchHelper.this.FlutterError;
            RecyclerView recyclerView = ItemTouchHelper.this.ArtificialStackFrames;
            if ((Callback.IsEnabledMessageCompanion(callback.IsEnabledMessage(recyclerView, childViewHolder), ViewCompat.WakelockPlusApiCompanioncodec2(recyclerView)) & 16711680) == 0 || motionEvent.getPointerId(0) != ItemTouchHelper.this.IsEnabledMessage) {
                return;
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(ItemTouchHelper.this.IsEnabledMessage);
            float x2 = motionEvent.getX(iFindPointerIndex);
            float y = motionEvent.getY(iFindPointerIndex);
            ItemTouchHelper.this.WakelockPlusApiCompanion = x2;
            ItemTouchHelper.this.ToggleMessage = y;
            ItemTouchHelper itemTouchHelper = ItemTouchHelper.this;
            itemTouchHelper.WakelockPlusApi = 0.0f;
            itemTouchHelper.IsEnabledMessageCompanion = 0.0f;
            Callback callback2 = ItemTouchHelper.this.FlutterError;
            ItemTouchHelper.this.ColorUtilsCompanion(childViewHolder, 2);
        }
    }

    static class RecoverAnimation implements Animator.AnimatorListener {
        final ValueAnimator ArtificialStackFrames;
        final int ColorUtilsCompanion;
        final int FlutterError;
        final float Messages_gKt;
        float ToggleMessage;
        final RecyclerView.ViewHolder WakelockPlusApiCodec;
        boolean WakelockPlusApiCompanion;
        final float WakelockPlusApiCompanionExternalSyntheticLambda0;
        final float WakelockPlusApiCompanionExternalSyntheticLambda1;
        final float WakelockPlusApiCompanioncodec2;
        float _BOUNDARY;
        float _CREATION;
        boolean WakelockPlusApi = false;
        boolean ToggleMessageCompanion = false;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        RecoverAnimation(RecyclerView.ViewHolder viewHolder, int i, int i2, float f, float f2, float f3, float f4) {
            this.FlutterError = i2;
            this.ColorUtilsCompanion = i;
            this.WakelockPlusApiCodec = viewHolder;
            this.Messages_gKt = f;
            this.WakelockPlusApiCompanioncodec2 = f2;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = f3;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f4;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.ArtificialStackFrames = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.recyclerview.widget.ItemTouchHelper.RecoverAnimation.1
                AnonymousClass1() {
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    RecoverAnimation.this.ToggleMessage = valueAnimator.getAnimatedFraction();
                }
            });
            valueAnimatorOfFloat.setTarget(viewHolder.itemView);
            valueAnimatorOfFloat.addListener(this);
            this.ToggleMessage = 0.0f;
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation$1 */
        class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
            AnonymousClass1() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RecoverAnimation.this.ToggleMessage = valueAnimator.getAnimatedFraction();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.ToggleMessageCompanion) {
                this.WakelockPlusApiCodec.setIsRecyclable(true);
            }
            this.ToggleMessageCompanion = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.ToggleMessage = 1.0f;
        }
    }

    public final void ColorUtilsCompanion(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.ArtificialStackFrames;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.removeItemDecoration(this);
            this.ArtificialStackFrames.removeOnItemTouchListener(this.IEngagementSignalsCallback);
            this.ArtificialStackFrames.removeOnChildAttachStateChangeListener(this);
            int size = this.WakelockPlusApiCodec.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                RecoverAnimation recoverAnimation = this.WakelockPlusApiCodec.get(0);
                recoverAnimation.ArtificialStackFrames.cancel();
                Callback.ColorUtilsCompanion(recoverAnimation.WakelockPlusApiCodec);
            }
            this.WakelockPlusApiCodec.clear();
            this.Messages_gKt = null;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
            VelocityTracker velocityTracker = this.ICustomTabsCallbackStub;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.ICustomTabsCallbackStub = null;
            }
            ItemTouchHelperGestureListener itemTouchHelperGestureListener = this.ICustomTabsCallbackStubProxy;
            if (itemTouchHelperGestureListener != null) {
                itemTouchHelperGestureListener.FlutterError = false;
                this.ICustomTabsCallbackStubProxy = null;
            }
            if (this.ToggleMessageCompanion != null) {
                this.ToggleMessageCompanion = null;
            }
        }
        this.ArtificialStackFrames = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.ICustomTabsService_Parcel = resources.getDimension(R.dimen.Messages_gKt);
            this.ICustomTabsService = resources.getDimension(R.dimen.FlutterError);
            this.ICustomTabsServiceStubProxy = ViewConfiguration.get(this.ArtificialStackFrames.getContext()).getScaledTouchSlop();
            this.ArtificialStackFrames.addItemDecoration(this);
            this.ArtificialStackFrames.addOnItemTouchListener(this.IEngagementSignalsCallback);
            this.ArtificialStackFrames.addOnChildAttachStateChangeListener(this);
            this.ICustomTabsCallbackStubProxy = new ItemTouchHelperGestureListener();
            this.ToggleMessageCompanion = new GestureDetectorCompat(this.ArtificialStackFrames.getContext(), this.ICustomTabsCallbackStubProxy);
        }
    }
}
