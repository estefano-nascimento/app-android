package com.facetec.sdk;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Handler;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.facetec.sdk.FaceTecVocalGuidanceCustomization;
import com.facetec.sdk.bl;
import com.facetec.sdk.gj;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class eb {
    private static Handler a = null;
    private static MediaPlayer b = null;
    static SharedPreferences c = null;
    private static Object d = new Object();
    static boolean e = false;
    private static MediaPlayer f = null;
    private static MediaPlayer g = null;
    private static MediaPlayer h = null;
    private static MediaPlayer i = null;
    private static MediaPlayer j = null;
    private static TextToSpeech k = null;
    private static boolean l = false;
    private static boolean m = false;
    private static boolean n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f180o = 0;
    private static String t = "";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(int i2) {
    }

    static void d(int i2) {
        f180o = i2;
    }

    static boolean d() {
        return l;
    }

    private static boolean g() {
        return b == null || g == null || f == null || i == null || h == null || j == null;
    }

    eb() {
    }

    enum c {
        GET_READY_PRESS_BUTTON_TAPPING("GET_READY_PRESS_BUTTON_TAPPING"),
        GET_READY_FRAME_YOUR_FACE_TAPPING("GET_READY_FRAME_YOUR_FACE_TAPPING"),
        GET_READY_PRESS_BUTTON_DELAYED("GET_READY_PRESS_BUTTON_DELAYED"),
        GET_READY_FRAME_YOUR_FACE_AUTOMATIC("GET_READY_FRAME_YOUR_FACE_AUTOMATIC"),
        RETRY_PRESS_BUTTON_TAPPING("RETRY_PRESS_BUTTON_TAPPING"),
        FACE_CAPTURE_UNZOOMED_FRAME_YOUR_FACE_TAPPING("FACE_CAPTURE_UNZOOMED_FRAME_YOUR_FACE_TAPPING"),
        FACE_CAPTURE_FRAME_YOUR_FACE_DELAYED("FACE_CAPTURE_FRAME_YOUR_FACE_DELAYED"),
        FACE_CAPTURE_ZOOMED_MOVE_CLOSER_TAPPING("FACE_CAPTURE_ZOOMED_MOVE_CLOSER_TAPPING"),
        FACE_CAPTURE_ZOOMED_PLEASE_FRAME_YOUR_FACE_TAPPING("FACE_CAPTURE_ZOOMED_PLEASE_FRAME_YOUR_FACE_TAPPING"),
        FACE_CAPTURE_MOVE_CLOSER_AUTOMATIC("FACE_CAPTURE_MOVE_CLOSER_AUTOMATIC"),
        FACE_CAPTURE_MOVE_CLOSER_DELAYED("FACE_CAPTURE_MOVE_CLOSER_DELAYED"),
        BLIND_USER_ASSIST_TAP_PROMPT("BLIND_USER_ASSIST_TAP_PROMPT"),
        BLIND_USER_ASSIST_FACESCAN_FEEDBACK("BLIND_USER_ASSIST_FACESCAN_FEEDBACK"),
        SUCCESS("SUCCESS"),
        UPLOADING("UPLOADING"),
        RETRY("RETRY");

        final String p;

        c(String str) {
            this.p = str;
        }
    }

    private static void a(Context context) {
        synchronized (eb.class) {
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getApplicationContext().getSystemService("accessibility");
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                Iterator<AccessibilityServiceInfo> it = accessibilityManager.getEnabledAccessibilityServiceList(1).iterator();
                while (it.hasNext()) {
                    if (it.next().getId().contains("TalkBackService")) {
                        l = true;
                    }
                }
            }
            if (l) {
                cq.O();
                if (k == null) {
                    k = new TextToSpeech(context, new TextToSpeech.OnInitListener() { // from class: com.facetec.sdk.eb$$ExternalSyntheticLambda1
                        @Override // android.speech.tts.TextToSpeech.OnInitListener
                        public final void onInit(int i2) {
                            eb.b(i2);
                        }
                    });
                }
            }
        }
    }

    static void c() {
        TextToSpeech textToSpeech = k;
        if (textToSpeech != null) {
            textToSpeech.shutdown();
            k = null;
        }
    }

    static void e() {
        cq.M("acced", n);
        cq.F("accen", t);
    }

    static void e(String str) {
        if (n || !m) {
            return;
        }
        n = true;
        t = str;
        e();
    }

    static void b() {
        TextToSpeech textToSpeech = k;
        if (textToSpeech == null || !textToSpeech.isSpeaking()) {
            return;
        }
        k.stop();
    }

    static void a(Context context, String str) {
        try {
            TextToSpeech textToSpeech = k;
            if (textToSpeech != null) {
                textToSpeech.speak(str, 0, null);
            }
        } catch (Throwable th) {
            t.c(context, com.facetec.sdk.c.VG_PLAY_SOUND_ERROR, th.getMessage(), th);
        }
    }

    static void b(Context context, c cVar) {
        if (l || !(ai.a || g() || b.isPlaying() || g.isPlaying() || f.isPlaying() || i.isPlaying() || h.isPlaying() || j.isPlaying() || FaceTecSDK.a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.NO_VOCAL_GUIDANCE)) {
            switch (AnonymousClass3.b[cVar.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    c(context, j);
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    c(context, b);
                    break;
                case 9:
                case 10:
                case 11:
                    c(context, g);
                    break;
                case 12:
                    c(context, h);
                    break;
                case 13:
                    c(context, i);
                    break;
                case 14:
                    c(context, f);
                    break;
                case 15:
                    a(context, context.getString(R.string.FaceTec_accessibility_tap_guidance));
                    break;
                case 16:
                    a(context, context.getString(f180o));
                    break;
            }
            t.c(context, cVar);
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.eb$3, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[c.values().length];
            b = iArr;
            try {
                iArr[c.GET_READY_PRESS_BUTTON_TAPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[c.GET_READY_PRESS_BUTTON_DELAYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[c.RETRY_PRESS_BUTTON_TAPPING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[c.GET_READY_FRAME_YOUR_FACE_TAPPING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[c.GET_READY_FRAME_YOUR_FACE_AUTOMATIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[c.FACE_CAPTURE_UNZOOMED_FRAME_YOUR_FACE_TAPPING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[c.FACE_CAPTURE_FRAME_YOUR_FACE_DELAYED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[c.FACE_CAPTURE_ZOOMED_PLEASE_FRAME_YOUR_FACE_TAPPING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[c.FACE_CAPTURE_ZOOMED_MOVE_CLOSER_TAPPING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[c.FACE_CAPTURE_MOVE_CLOSER_AUTOMATIC.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[c.FACE_CAPTURE_MOVE_CLOSER_DELAYED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[c.SUCCESS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[c.UPLOADING.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[c.RETRY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[c.BLIND_USER_ASSIST_TAP_PROMPT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[c.BLIND_USER_ASSIST_FACESCAN_FEEDBACK.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    static void d(Context context) {
        Context applicationContext = context.getApplicationContext();
        FaceTecVocalGuidanceCustomization faceTecVocalGuidanceCustomization = FaceTecSDK.a.vocalGuidanceCustomization;
        a(applicationContext);
        b = c(applicationContext, faceTecVocalGuidanceCustomization.pleaseFrameYourFaceInTheOvalSoundFile);
        g = c(applicationContext, faceTecVocalGuidanceCustomization.pleaseMoveCloserSoundFile);
        f = c(applicationContext, faceTecVocalGuidanceCustomization.pleaseRetrySoundFile);
        i = c(applicationContext, faceTecVocalGuidanceCustomization.uploadingSoundFile);
        h = c(applicationContext, faceTecVocalGuidanceCustomization.facescanSuccessfulSoundFile);
        j = c(applicationContext, faceTecVocalGuidanceCustomization.pleasePressTheButtonToStartSoundFile);
        if (g()) {
            Log.i("FaceTecSDK", "WARNING: Vocal Guidance files were not provided.\nThese files can be set using FaceTecVocalGuidanceCustomization.\nDocumentation: https://dev.facetec.com/ui-customization#vocal-guidance\n");
            FaceTecSDK.a.vocalGuidanceCustomization.mode = FaceTecVocalGuidanceCustomization.VocalGuidanceMode.NO_VOCAL_GUIDANCE;
        }
        SharedPreferences sharedPreferencesG = bj.g(applicationContext);
        c = sharedPreferencesG;
        e = sharedPreferencesG.getBoolean("facetecMoveCloserSoundHasBeenPlayed", false);
        m = true;
    }

    private static MediaPlayer c(Context context, int i2) {
        if (i2 == -1) {
            return null;
        }
        return MediaPlayer.create(context, i2);
    }

    private static void c(Context context, MediaPlayer mediaPlayer) {
        if (d()) {
            return;
        }
        try {
            mediaPlayer.start();
        } catch (Throwable th) {
            t.c(context, com.facetec.sdk.c.VG_PLAY_SOUND_ERROR, th.getMessage(), th);
        }
    }

    static void a() {
        MediaPlayer mediaPlayer = b;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            b = null;
        }
        MediaPlayer mediaPlayer2 = g;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
            g = null;
        }
        MediaPlayer mediaPlayer3 = f;
        if (mediaPlayer3 != null) {
            mediaPlayer3.release();
            f = null;
        }
        MediaPlayer mediaPlayer4 = j;
        if (mediaPlayer4 != null) {
            mediaPlayer4.release();
            j = null;
        }
        MediaPlayer mediaPlayer5 = i;
        if (mediaPlayer5 != null) {
            mediaPlayer5.release();
            i = null;
        }
        MediaPlayer mediaPlayer6 = h;
        if (mediaPlayer6 != null) {
            mediaPlayer6.release();
            h = null;
        }
        if (c != null) {
            h = null;
        }
    }

    static void e(final Context context) {
        a = new Handler();
        Runnable runnable = new Runnable() { // from class: com.facetec.sdk.eb$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                eb.b(context);
            }
        };
        if (FaceTecSDK.a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
            a.postDelayed(runnable, 4500L);
        } else if (FaceTecSDK.a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.MINIMAL_VOCAL_GUIDANCE) {
            a.postDelayed(runnable, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Context context) {
        if (cq.j() == cm.ZOOM_FAR) {
            b(context, c.FACE_CAPTURE_FRAME_YOUR_FACE_DELAYED);
        }
    }

    static void i() {
        synchronized (d) {
            Handler handler = a;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                a = null;
            }
        }
    }

    static void d(final bl blVar) {
        if (FaceTecSDK.a.vocalGuidanceCustomization.mode != FaceTecVocalGuidanceCustomization.VocalGuidanceMode.NO_VOCAL_GUIDANCE) {
            blVar.M.setOnTouchListener(new View.OnTouchListener() { // from class: com.facetec.sdk.eb$$ExternalSyntheticLambda2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return eb.b(blVar, blVar, view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(bl blVar, Context context, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (blVar.getFragmentManager().findFragmentByTag("PreEnroll") != null) {
                bg bgVar = (bg) blVar.getFragmentManager().findFragmentByTag("PreEnroll");
                if (bgVar.e == null || bx.n) {
                    return true;
                }
                if (bgVar.e.isEnabled()) {
                    b(context, c.GET_READY_PRESS_BUTTON_TAPPING);
                } else {
                    b(context, c.FACE_CAPTURE_UNZOOMED_FRAME_YOUR_FACE_TAPPING);
                }
            } else if (blVar.getFragmentManager().findFragmentByTag("RetryFaceScan") != null) {
                bg bgVar2 = (bg) blVar.getFragmentManager().findFragmentByTag("RetryFaceScan");
                if (bgVar2.e == null || cx.n) {
                    return true;
                }
                if (bgVar2.e.isEnabled()) {
                    b(context, c.GET_READY_PRESS_BUTTON_TAPPING);
                } else if (((cx) bgVar2).f160o == 1) {
                    b(context, c.FACE_CAPTURE_UNZOOMED_FRAME_YOUR_FACE_TAPPING);
                }
            } else if (blVar.getFragmentManager().findFragmentByTag("FaceScan") != null) {
                if (blVar.H != bl.d.FACESCAN_SESSION_STARTED) {
                    if (((az) blVar.getFragmentManager().findFragmentByTag("FaceScan")).c == ct.FRAME_YOUR_FACE) {
                        b(context, c.FACE_CAPTURE_ZOOMED_PLEASE_FRAME_YOUR_FACE_TAPPING);
                    }
                } else if (cq.j() == cm.ZOOM_CLOSE) {
                    int iB = gj.AnonymousClass32.b();
                    int iB2 = gj.AnonymousClass32.b();
                    if (((cl) cq.c(984600981, -984600979, gj.AnonymousClass32.b(), iB, gj.AnonymousClass32.b(), new Object[0], iB2)) == cl.MOVE_FACE_CLOSER) {
                        b(context, c.FACE_CAPTURE_ZOOMED_MOVE_CLOSER_TAPPING);
                    } else {
                        int iB3 = gj.AnonymousClass32.b();
                        int iB4 = gj.AnonymousClass32.b();
                        if (((cl) cq.c(984600981, -984600979, gj.AnonymousClass32.b(), iB3, gj.AnonymousClass32.b(), new Object[0], iB4)) != cl.HOLD_STEADY) {
                            b(context, c.FACE_CAPTURE_ZOOMED_PLEASE_FRAME_YOUR_FACE_TAPPING);
                        }
                    }
                } else if (cq.j() == cm.ZOOM_FAR) {
                    int iB5 = gj.AnonymousClass32.b();
                    int iB6 = gj.AnonymousClass32.b();
                    if (((cl) cq.c(984600981, -984600979, gj.AnonymousClass32.b(), iB5, gj.AnonymousClass32.b(), new Object[0], iB6)) != cl.HOLD_STEADY) {
                        b(context, c.FACE_CAPTURE_UNZOOMED_FRAME_YOUR_FACE_TAPPING);
                    }
                }
            }
        }
        return true;
    }
}
