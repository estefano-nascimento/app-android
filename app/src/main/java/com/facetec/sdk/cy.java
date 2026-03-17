package com.facetec.sdk;

import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facetec.sdk.FaceTecVocalGuidanceCustomization;
import com.facetec.sdk.b;
import com.facetec.sdk.eb;

/* JADX INFO: loaded from: classes4.dex */
class cy extends LinearLayout {
    TextView a;
    cl b;
    View c;
    int d;
    ct e;
    Animator f;
    boolean g;
    final b h;
    Handler i;
    Animator j;
    private Animation l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f161o;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        this.g = false;
    }

    public cy(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f161o = 500;
        this.b = cl.FACE_NOT_FOUND;
        this.e = ct.FRAME_YOUR_FACE;
        this.d = 0;
        this.g = false;
        this.h = new b() { // from class: com.facetec.sdk.cy$$ExternalSyntheticLambda3
            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationCancel(Animator animator) {
                b.CC.$default$onAnimationCancel(this, animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.f$0.e(animator);
            }

            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationRepeat(Animator animator) {
                b.CC.$default$onAnimationRepeat(this, animator);
            }

            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationStart(Animator animator) {
                b.CC.$default$onAnimationStart(this, animator);
            }
        };
    }

    public final void a() {
        final int i = 500;
        postDelayed(new Runnable() { // from class: com.facetec.sdk.cy$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(i);
            }
        }, 50L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(int i) {
        float y = getY();
        setVisibility(0);
        setAlpha(0.0f);
        setY(y - (this.c.getHeight() / 2));
        animate().setDuration(i).alpha(1.0f).y(y).setListener(null).start();
    }

    public final void d() {
        if (this.d == R.string.FaceTec_feedback_move_phone_closer) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.15f, 1.0f, 1.15f, 1, 0.5f, 1, 0.5f);
            this.l = scaleAnimation;
            scaleAnimation.setDuration(1000L);
            this.l.setRepeatMode(2);
            this.l.setRepeatCount(-1);
            this.a.startAnimation(this.l);
            if (FaceTecSDK.a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE || FaceTecSDK.a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.NO_VOCAL_GUIDANCE) {
                return;
            }
            Handler handler = new Handler();
            this.i = handler;
            handler.postDelayed(new Runnable() { // from class: com.facetec.sdk.cy$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b();
                }
            }, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        if (eb.e || this.d != R.string.FaceTec_feedback_move_phone_closer) {
            return;
        }
        eb.b(getContext(), eb.c.FACE_CAPTURE_MOVE_CLOSER_DELAYED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Animator animator) {
        dl.d(this.a, this.d);
        Animation animation = this.l;
        if (animation != null) {
            animation.cancel();
            this.l = null;
            this.a.setScaleX(1.0f);
            this.a.setScaleY(1.0f);
        }
        this.j.start();
    }

    final void e(int i) {
        if (this.g || i == this.d) {
            return;
        }
        this.d = i;
        this.g = true;
        eb.d(i);
        this.f.start();
        postDelayed(new Runnable() { // from class: com.facetec.sdk.cy$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        }, 1000L);
    }

    static int a(ct ctVar) {
        int i = R.string.FaceTec_presession_frame_your_face;
        switch (AnonymousClass3.b[ctVar.ordinal()]) {
            case 1:
                return R.string.FaceTec_presession_frame_your_face;
            case 2:
                return R.string.FaceTec_presession_frame_your_face;
            case 3:
                return R.string.FaceTec_presession_remove_dark_glasses;
            case 4:
                return R.string.FaceTec_presession_position_face_straight_in_oval;
            case 5:
                return R.string.FaceTec_presession_conditions_too_bright;
            case 6:
                return R.string.FaceTec_presession_brighten_your_environment;
            case 7:
                return R.string.FaceTec_presession_neutral_expression;
            case 8:
                return R.string.FaceTec_presession_hold_steady_3;
            case 9:
                return R.string.FaceTec_presession_hold_steady_2;
            case 10:
                return R.string.FaceTec_presession_hold_steady_1;
            case 11:
                return R.string.FaceTec_feedback_move_phone_closer;
            case 12:
                return R.string.FaceTec_feedback_move_phone_away;
            default:
                return i;
        }
    }

    static int a(cl clVar) {
        boolean zD = eb.d();
        int i = R.string.FaceTec_feedback_face_not_found;
        switch (AnonymousClass3.e[clVar.ordinal()]) {
            case 1:
                return R.string.FaceTec_feedback_hold_steady;
            case 2:
                return zD ? R.string.FaceTec_accessibility_feedback_face_not_on_camera : R.string.FaceTec_feedback_face_not_found;
            case 3:
                return zD ? R.string.FaceTec_accessibility_feedback_move_phone_closer : R.string.FaceTec_feedback_move_phone_closer;
            case 4:
                return zD ? R.string.FaceTec_accessibility_feedback_move_phone_closer : R.string.FaceTec_feedback_move_phone_closer;
            case 5:
                return zD ? R.string.FaceTec_accessibility_feedback_move_phone_away : R.string.FaceTec_feedback_move_phone_away;
            case 6:
                return zD ? R.string.FaceTec_accessibility_feedback_move_phone_away : R.string.FaceTec_feedback_move_phone_away;
            case 7:
                return zD ? R.string.FaceTec_accessibility_feedback_face_too_high : R.string.FaceTec_feedback_center_face;
            case 8:
                return zD ? R.string.FaceTec_accessibility_feedback_face_too_low : R.string.FaceTec_feedback_center_face;
            case 9:
                return zD ? R.string.FaceTec_accessibility_feedback_face_too_far_left : R.string.FaceTec_feedback_center_face;
            case 10:
                return zD ? R.string.FaceTec_accessibility_feedback_face_too_far_right : R.string.FaceTec_feedback_center_face;
            case 11:
                return zD ? R.string.FaceTec_accessibility_feedback_face_rotated_too_far_left : R.string.FaceTec_feedback_face_not_upright;
            case 12:
                return zD ? R.string.FaceTec_accessibility_feedback_face_rotated_too_far_right : R.string.FaceTec_feedback_face_not_upright;
            case 13:
                return zD ? R.string.FaceTec_accessibility_feedback_hold_device_to_eye_level : R.string.FaceTec_feedback_move_phone_to_eye_level;
            case 14:
                return zD ? R.string.FaceTec_accessibility_feedback_face_pointing_too_far_left : R.string.FaceTec_feedback_face_not_looking_straight_ahead;
            case 15:
                return zD ? R.string.FaceTec_accessibility_feedback_face_pointing_too_far_right : R.string.FaceTec_feedback_face_not_looking_straight_ahead;
            case 16:
                return R.string.FaceTec_feedback_face_not_looking_straight_ahead;
            case 17:
                return R.string.FaceTec_feedback_use_even_lighting;
            default:
                return i;
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.cy$3, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[cl.values().length];
            e = iArr;
            try {
                iArr[cl.HOLD_STEADY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                e[cl.FACE_NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                e[cl.MOVE_FACE_CLOSER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                e[cl.MOVE_FACE_EVEN_CLOSER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                e[cl.MOVE_FACE_FURTHER_AWAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                e[cl.MOVE_FACE_AWAY_A_LITTLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                e[cl.FACE_CENTERED_TOO_FAR_TOP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                e[cl.FACE_CENTERED_TOO_FAR_BOTTOM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                e[cl.FACE_CENTERED_TOO_FAR_LEFT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                e[cl.FACE_CENTERED_TOO_FAR_RIGHT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                e[cl.FACE_ROTATED_TOO_FAR_LEFT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                e[cl.FACE_ROTATED_TOO_FAR_RIGHT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                e[cl.MOVE_PHONE_TO_EYE_LEVEL.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                e[cl.FACE_LOOKING_TOO_FAR_LEFT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                e[cl.FACE_LOOKING_TOO_FAR_RIGHT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                e[cl.FACE_NOT_LOOKING_STRAIGHT_AHEAD.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                e[cl.USE_EVEN_LIGHTING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            int[] iArr2 = new int[ct.values().length];
            b = iArr2;
            try {
                iArr2[ct.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                b[ct.FRAME_YOUR_FACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                b[ct.WEARING_SUNGLASSES.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                b[ct.BAD_POSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                b[ct.TOO_BRIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                b[ct.TOO_DARK.ordinal()] = 6;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                b[ct.MAKING_FACE.ordinal()] = 7;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                b[ct.HOLD_STEADY_3.ordinal()] = 8;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                b[ct.HOLD_STEADY_2.ordinal()] = 9;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                b[ct.HOLD_STEADY_1.ordinal()] = 10;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                b[ct.MOVE_CLOSER.ordinal()] = 11;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                b[ct.MOVE_AWAY.ordinal()] = 12;
            } catch (NoSuchFieldError unused29) {
            }
        }
    }
}
