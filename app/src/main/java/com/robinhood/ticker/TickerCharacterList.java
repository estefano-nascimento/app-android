package com.robinhood.ticker;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class TickerCharacterList {
    final char[] ColorUtils;
    final int FlutterError;
    final Map<Character, Integer> IsEnabledMessageCompanion;

    TickerCharacterList(String str) {
        int i = 0;
        if (str.contains(Character.toString((char) 0))) {
            throw new IllegalArgumentException("You cannot include TickerUtils.EMPTY_CHAR in the character list.");
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        this.FlutterError = length;
        this.IsEnabledMessageCompanion = new HashMap(length);
        for (int i2 = 0; i2 < length; i2++) {
            this.IsEnabledMessageCompanion.put(Character.valueOf(charArray[i2]), Integer.valueOf(i2));
        }
        char[] cArr = new char[(length * 2) + 1];
        this.ColorUtils = cArr;
        cArr[0] = 0;
        while (i < length) {
            char[] cArr2 = this.ColorUtils;
            int i3 = i + 1;
            cArr2[i3] = charArray[i];
            cArr2[length + 1 + i] = charArray[i];
            i = i3;
        }
    }

    final int ColorUtils(char c) {
        if (c == 0) {
            return 0;
        }
        if (this.IsEnabledMessageCompanion.containsKey(Character.valueOf(c))) {
            return this.IsEnabledMessageCompanion.get(Character.valueOf(c)).intValue() + 1;
        }
        return -1;
    }

    class CharacterIndices {
        final int ColorUtilsCompanion;
        final int FlutterError;

        public CharacterIndices(int i, int i2) {
            this.ColorUtilsCompanion = i;
            this.FlutterError = i2;
        }
    }
}
