package androidx.media3.decoder;

import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.DecoderOutputBuffer;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends DecoderOutputBuffer, E extends DecoderException> implements Decoder<I, O, E> {
    private final I[] ColorUtils;
    private int ColorUtilsCompanion;
    private int FlutterError;
    private final O[] IsEnabledMessage;
    private final Thread IsEnabledMessageCompanion;
    private E ToggleMessage;
    private boolean ToggleMessageCompanion;
    private boolean WakelockPlusApiCodec;
    private I WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Object WakelockPlusApi = new Object();
    private long Messages_gKt = C.TIME_UNSET;
    private final ArrayDeque<I> WakelockPlusApiCompanionExternalSyntheticLambda0 = new ArrayDeque<>();
    private final ArrayDeque<O> ArtificialStackFrames = new ArrayDeque<>();

    protected abstract I ColorUtilsCompanion();

    protected abstract E IsEnabledMessage(Throwable th);

    protected abstract E IsEnabledMessageCompanion(I i, O o2, boolean z);

    protected abstract O WakelockPlusApi();

    public SimpleDecoder(I[] iArr, O[] oArr) {
        this.ColorUtils = iArr;
        this.FlutterError = iArr.length;
        for (int i = 0; i < this.FlutterError; i++) {
            ((I[]) this.ColorUtils)[i] = ColorUtilsCompanion();
        }
        this.IsEnabledMessage = oArr;
        this.ColorUtilsCompanion = oArr.length;
        for (int i2 = 0; i2 < this.ColorUtilsCompanion; i2++) {
            ((O[]) this.IsEnabledMessage)[i2] = WakelockPlusApi();
        }
        Thread thread = new Thread("ExoPlayer:SimpleDecoder") { // from class: androidx.media3.decoder.SimpleDecoder.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                SimpleDecoder.ColorUtils(SimpleDecoder.this);
            }
        };
        this.IsEnabledMessageCompanion = thread;
        thread.start();
    }

    protected final void WakelockPlusApiCompanion() {
        Assertions.FlutterError(this.FlutterError == this.ColorUtils.length);
        for (I i : this.ColorUtils) {
            i.ColorUtilsCompanion(1024);
        }
    }

    private boolean ColorUtilsCompanion(long j) {
        boolean z;
        synchronized (this.WakelockPlusApi) {
            long j2 = this.Messages_gKt;
            z = j2 == C.TIME_UNSET || j >= j2;
        }
        return z;
    }

    @Override // androidx.media3.decoder.Decoder
    public final void FlutterError(long j) {
        synchronized (this.WakelockPlusApi) {
            Assertions.FlutterError(this.FlutterError == this.ColorUtils.length || this.ToggleMessageCompanion);
            this.Messages_gKt = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: merged with bridge method [inline-methods] */
    public I IsEnabledMessageCompanion() throws DecoderException {
        I i;
        synchronized (this.WakelockPlusApi) {
            E e = this.ToggleMessage;
            if (e == null) {
                Assertions.FlutterError(this.WakelockPlusApiCompanion == null);
                int i2 = this.FlutterError;
                if (i2 == 0) {
                    i = null;
                } else {
                    I[] iArr = this.ColorUtils;
                    int i3 = i2 - 1;
                    this.FlutterError = i3;
                    i = iArr[i3];
                }
                this.WakelockPlusApiCompanion = i;
            } else {
                throw e;
            }
        }
        return i;
    }

    @Override // androidx.media3.decoder.Decoder
    public final void IsEnabledMessageCompanion(I i) throws DecoderException {
        synchronized (this.WakelockPlusApi) {
            E e = this.ToggleMessage;
            if (e == null) {
                Assertions.ColorUtilsCompanion(i == this.WakelockPlusApiCompanion);
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.addLast(i);
                Messages_gKt();
                this.WakelockPlusApiCompanion = null;
            } else {
                throw e;
            }
        }
    }

    @Override // androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: ToggleMessage, reason: merged with bridge method [inline-methods] */
    public final O ColorUtils() throws DecoderException {
        synchronized (this.WakelockPlusApi) {
            E e = this.ToggleMessage;
            if (e == null) {
                if (this.ArtificialStackFrames.isEmpty()) {
                    return null;
                }
                return this.ArtificialStackFrames.removeFirst();
            }
            throw e;
        }
    }

    public final void FlutterError(O o2) {
        synchronized (this.WakelockPlusApi) {
            o2.FlutterError();
            O[] oArr = this.IsEnabledMessage;
            int i = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = i + 1;
            oArr[i] = o2;
            Messages_gKt();
        }
    }

    @Override // androidx.media3.decoder.Decoder
    public final void IsEnabledMessage() {
        synchronized (this.WakelockPlusApi) {
            this.ToggleMessageCompanion = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
            I i = this.WakelockPlusApiCompanion;
            if (i != null) {
                i.FlutterError();
                I[] iArr = this.ColorUtils;
                int i2 = this.FlutterError;
                this.FlutterError = i2 + 1;
                iArr[i2] = i;
                this.WakelockPlusApiCompanion = null;
            }
            while (!this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty()) {
                I iRemoveFirst = this.WakelockPlusApiCompanionExternalSyntheticLambda0.removeFirst();
                iRemoveFirst.FlutterError();
                I[] iArr2 = this.ColorUtils;
                int i3 = this.FlutterError;
                this.FlutterError = i3 + 1;
                iArr2[i3] = iRemoveFirst;
            }
            while (!this.ArtificialStackFrames.isEmpty()) {
                this.ArtificialStackFrames.removeFirst().ColorUtilsCompanion();
            }
        }
    }

    @Override // androidx.media3.decoder.Decoder
    public final void FlutterError() {
        synchronized (this.WakelockPlusApi) {
            this.WakelockPlusApiCodec = true;
            this.WakelockPlusApi.notify();
        }
        try {
            this.IsEnabledMessageCompanion.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    private void Messages_gKt() {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty() || this.ColorUtilsCompanion <= 0) {
            return;
        }
        this.WakelockPlusApi.notify();
    }

    private boolean ToggleMessageCompanion() throws InterruptedException {
        E e;
        synchronized (this.WakelockPlusApi) {
            while (!this.WakelockPlusApiCodec && (this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty() || this.ColorUtilsCompanion <= 0)) {
                this.WakelockPlusApi.wait();
            }
            if (this.WakelockPlusApiCodec) {
                return false;
            }
            I iRemoveFirst = this.WakelockPlusApiCompanionExternalSyntheticLambda0.removeFirst();
            O[] oArr = this.IsEnabledMessage;
            int i = this.ColorUtilsCompanion - 1;
            this.ColorUtilsCompanion = i;
            O o2 = oArr[i];
            boolean z = this.ToggleMessageCompanion;
            this.ToggleMessageCompanion = false;
            if ((iRemoveFirst.IsEnabledMessage & 4) != 4) {
                o2.FlutterError = iRemoveFirst.ToggleMessage;
                if ((iRemoveFirst.IsEnabledMessage & C.BUFFER_FLAG_FIRST_SAMPLE) == 134217728) {
                    o2.IsEnabledMessage |= C.BUFFER_FLAG_FIRST_SAMPLE;
                }
                if (!ColorUtilsCompanion(iRemoveFirst.ToggleMessage)) {
                    o2.IsEnabledMessageCompanion = true;
                }
                try {
                    e = (E) IsEnabledMessageCompanion(iRemoveFirst, o2, z);
                } catch (OutOfMemoryError e2) {
                    e = (E) IsEnabledMessage(e2);
                } catch (RuntimeException e3) {
                    e = (E) IsEnabledMessage(e3);
                }
                if (e != null) {
                    synchronized (this.WakelockPlusApi) {
                        this.ToggleMessage = e;
                    }
                    return false;
                }
            } else {
                o2.IsEnabledMessage |= 4;
            }
            synchronized (this.WakelockPlusApi) {
                if (this.ToggleMessageCompanion) {
                    o2.ColorUtilsCompanion();
                } else if (o2.IsEnabledMessageCompanion) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1++;
                    o2.ColorUtilsCompanion();
                } else {
                    o2.ColorUtils = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
                    this.ArtificialStackFrames.addLast(o2);
                }
                iRemoveFirst.FlutterError();
                I[] iArr = this.ColorUtils;
                int i2 = this.FlutterError;
                this.FlutterError = i2 + 1;
                iArr[i2] = iRemoveFirst;
            }
            return true;
        }
    }

    static /* synthetic */ void ColorUtils(SimpleDecoder simpleDecoder) {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (simpleDecoder.ToggleMessageCompanion());
    }
}
