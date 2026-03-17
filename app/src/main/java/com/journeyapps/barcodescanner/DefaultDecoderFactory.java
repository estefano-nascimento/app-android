package com.journeyapps.barcodescanner;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultDecoderFactory implements DecoderFactory {
    private Map<DecodeHintType, ?> ColorUtils;
    private Collection<BarcodeFormat> ColorUtilsCompanion;
    private String IsEnabledMessage;
    private int IsEnabledMessageCompanion;

    public DefaultDecoderFactory() {
    }

    public DefaultDecoderFactory(Collection<BarcodeFormat> collection, Map<DecodeHintType, ?> map, String str, int i) {
        this.ColorUtilsCompanion = collection;
        this.ColorUtils = map;
        this.IsEnabledMessage = str;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // com.journeyapps.barcodescanner.DecoderFactory
    public final Decoder ColorUtils(Map<DecodeHintType, ?> map) {
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        enumMap.putAll(map);
        Map<DecodeHintType, ?> map2 = this.ColorUtils;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        if (this.ColorUtilsCompanion != null) {
            enumMap.put(DecodeHintType.POSSIBLE_FORMATS, this.ColorUtilsCompanion);
        }
        if (this.IsEnabledMessage != null) {
            enumMap.put(DecodeHintType.CHARACTER_SET, this.IsEnabledMessage);
        }
        MultiFormatReader multiFormatReader = new MultiFormatReader();
        multiFormatReader.setHints(enumMap);
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            return new Decoder(multiFormatReader);
        }
        if (i == 1) {
            return new InvertedDecoder(multiFormatReader);
        }
        if (i == 2) {
            return new MixedDecoder(multiFormatReader);
        }
        return new Decoder(multiFormatReader);
    }
}
