package com.journeyapps.barcodescanner;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.Reader;
import com.google.zxing.common.HybridBinarizer;

/* JADX INFO: loaded from: classes10.dex */
public class MixedDecoder extends Decoder {
    private boolean ColorUtilsCompanion;

    public MixedDecoder(Reader reader) {
        super(reader);
        this.ColorUtilsCompanion = true;
    }

    @Override // com.journeyapps.barcodescanner.Decoder
    protected final BinaryBitmap IsEnabledMessage(LuminanceSource luminanceSource) {
        if (this.ColorUtilsCompanion) {
            this.ColorUtilsCompanion = false;
            return new BinaryBitmap(new HybridBinarizer(luminanceSource.invert()));
        }
        this.ColorUtilsCompanion = true;
        return new BinaryBitmap(new HybridBinarizer(luminanceSource));
    }
}
