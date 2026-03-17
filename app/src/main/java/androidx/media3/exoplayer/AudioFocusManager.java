package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline5;
import androidx.media3.exoplayer.AudioFocusManager;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
final class AudioFocusManager {
    private AudioAttributes ColorUtils;
    private AudioFocusRequest ColorUtilsCompanion;
    float FlutterError = 1.0f;
    private int IsEnabledMessage = 0;
    PlayerControl IsEnabledMessageCompanion;
    private final AudioFocusListener Messages_gKt;
    private final AudioManager ToggleMessage;
    private int ToggleMessageCompanion;
    private boolean WakelockPlusApi;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayerCommand {
    }

    public interface PlayerControl {
        void ColorUtilsCompanion(int i);

        void IsEnabledMessage();
    }

    public AudioFocusManager(Context context, Handler handler, PlayerControl playerControl) {
        this.ToggleMessage = (AudioManager) Assertions.FlutterError((AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO));
        this.IsEnabledMessageCompanion = playerControl;
        this.Messages_gKt = new AudioFocusListener(handler);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(androidx.media3.common.AudioAttributes r6) {
        /*
            r5 = this;
            androidx.media3.common.AudioAttributes r0 = r5.ColorUtils
            boolean r0 = androidx.media3.common.util.Util.IsEnabledMessageCompanion(r0, r6)
            if (r0 != 0) goto L47
            r5.ColorUtils = r6
            r0 = 0
            r1 = 1
            if (r6 != 0) goto L10
        Le:
            r3 = r0
            goto L3b
        L10:
            int r2 = r6.ToggleMessage
            r3 = 2
            java.lang.String r4 = "AudioFocusManager"
            switch(r2) {
                case 0: goto L35;
                case 1: goto L3a;
                case 2: goto L3b;
                case 3: goto Le;
                case 4: goto L3b;
                case 5: goto L33;
                case 6: goto L33;
                case 7: goto L33;
                case 8: goto L33;
                case 9: goto L33;
                case 10: goto L33;
                case 11: goto L2e;
                case 12: goto L33;
                case 13: goto L33;
                case 14: goto L3a;
                case 15: goto L18;
                case 16: goto L2c;
                default: goto L18;
            }
        L18:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unidentified audio usage: "
            r2.<init>(r3)
            int r6 = r6.ToggleMessage
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            androidx.media3.common.util.Log.ColorUtils(r4, r6)
            goto Le
        L2c:
            r3 = 4
            goto L3b
        L2e:
            int r6 = r6.ColorUtils
            if (r6 != r1) goto L33
            goto L3b
        L33:
            r3 = 3
            goto L3b
        L35:
            java.lang.String r6 = "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default."
            androidx.media3.common.util.Log.ColorUtils(r4, r6)
        L3a:
            r3 = r1
        L3b:
            r5.ToggleMessageCompanion = r3
            if (r3 == r1) goto L41
            if (r3 != 0) goto L42
        L41:
            r0 = r1
        L42:
            java.lang.String r6 = "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME."
            androidx.media3.common.util.Assertions.FlutterError(r0, r6)
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.AudioFocusManager.FlutterError(androidx.media3.common.AudioAttributes):void");
    }

    final void FlutterError() {
        int i = this.IsEnabledMessage;
        if (i == 1 || i == 0) {
            return;
        }
        if (Util.ToggleMessage >= 26) {
            AudioFocusRequest audioFocusRequest = this.ColorUtilsCompanion;
            if (audioFocusRequest != null) {
                this.ToggleMessage.abandonAudioFocusRequest(audioFocusRequest);
                return;
            }
            return;
        }
        this.ToggleMessage.abandonAudioFocus(this.Messages_gKt);
    }

    final void IsEnabledMessage(int i) {
        if (this.IsEnabledMessage == i) {
            return;
        }
        this.IsEnabledMessage = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.FlutterError == f) {
            return;
        }
        this.FlutterError = f;
        PlayerControl playerControl = this.IsEnabledMessageCompanion;
        if (playerControl != null) {
            playerControl.IsEnabledMessage();
        }
    }

    class AudioFocusListener implements AudioManager.OnAudioFocusChangeListener {
        private final Handler IsEnabledMessageCompanion;

        public AudioFocusListener(Handler handler) {
            this.IsEnabledMessageCompanion = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            this.IsEnabledMessageCompanion.post(new Runnable() { // from class: androidx.media3.exoplayer.AudioFocusManager$AudioFocusListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AudioFocusManager.AudioFocusListener audioFocusListener = this.IsEnabledMessageCompanion;
                    AudioFocusManager.IsEnabledMessage(AudioFocusManager.this, i);
                }
            });
        }
    }

    static /* synthetic */ void IsEnabledMessage(AudioFocusManager audioFocusManager, int i) {
        AudioAttributes audioAttributes;
        if (i == -3 || i == -2) {
            if (i == -2 || ((audioAttributes = audioFocusManager.ColorUtils) != null && audioAttributes.ColorUtils == 1)) {
                PlayerControl playerControl = audioFocusManager.IsEnabledMessageCompanion;
                if (playerControl != null) {
                    playerControl.ColorUtilsCompanion(0);
                }
                audioFocusManager.IsEnabledMessage(3);
                return;
            }
            audioFocusManager.IsEnabledMessage(4);
            return;
        }
        if (i == -1) {
            PlayerControl playerControl2 = audioFocusManager.IsEnabledMessageCompanion;
            if (playerControl2 != null) {
                playerControl2.ColorUtilsCompanion(-1);
            }
            audioFocusManager.FlutterError();
            audioFocusManager.IsEnabledMessage(1);
            return;
        }
        if (i == 1) {
            audioFocusManager.IsEnabledMessage(2);
            PlayerControl playerControl3 = audioFocusManager.IsEnabledMessageCompanion;
            if (playerControl3 != null) {
                playerControl3.ColorUtilsCompanion(1);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder("Unknown focus change type: ");
        sb.append(i);
        Log.ColorUtils("AudioFocusManager", sb.toString());
    }

    public final int ColorUtils(boolean z, int i) {
        int iRequestAudioFocus;
        AudioFocusRequest.Builder builderLo_;
        if (i == 1 || this.ToggleMessageCompanion != 1) {
            FlutterError();
            IsEnabledMessage(0);
            return 1;
        }
        if (z) {
            if (this.IsEnabledMessage == 2) {
                return 1;
            }
            if (Util.ToggleMessage < 26) {
                iRequestAudioFocus = this.ToggleMessage.requestAudioFocus(this.Messages_gKt, Util.ToggleMessageCompanion(((AudioAttributes) Assertions.FlutterError(this.ColorUtils)).ToggleMessage), this.ToggleMessageCompanion);
            } else {
                AudioFocusRequest audioFocusRequest = this.ColorUtilsCompanion;
                if (audioFocusRequest == null || this.WakelockPlusApi) {
                    if (audioFocusRequest == null) {
                        Util$$ExternalSyntheticApiModelOutline5.ToggleMessage();
                        builderLo_ = Util$$ExternalSyntheticApiModelOutline5.lk_(this.ToggleMessageCompanion);
                    } else {
                        Util$$ExternalSyntheticApiModelOutline5.ToggleMessage();
                        builderLo_ = Util$$ExternalSyntheticApiModelOutline5.lo_(this.ColorUtilsCompanion);
                    }
                    AudioAttributes audioAttributes = this.ColorUtils;
                    boolean z2 = audioAttributes != null && audioAttributes.ColorUtils == 1;
                    AudioAttributes audioAttributes2 = (AudioAttributes) Assertions.FlutterError(this.ColorUtils);
                    if (audioAttributes2.FlutterError == null) {
                        audioAttributes2.FlutterError = new AudioAttributes.AudioAttributesV21();
                    }
                    this.ColorUtilsCompanion = builderLo_.setAudioAttributes(audioAttributes2.FlutterError.IsEnabledMessage).setWillPauseWhenDucked(z2).setOnAudioFocusChangeListener(this.Messages_gKt).build();
                    this.WakelockPlusApi = false;
                }
                iRequestAudioFocus = this.ToggleMessage.requestAudioFocus(this.ColorUtilsCompanion);
            }
            if (iRequestAudioFocus == 1) {
                IsEnabledMessage(2);
                return 1;
            }
            IsEnabledMessage(1);
            return -1;
        }
        int i2 = this.IsEnabledMessage;
        if (i2 != 1) {
            return i2 != 3 ? 1 : 0;
        }
        return -1;
    }
}
