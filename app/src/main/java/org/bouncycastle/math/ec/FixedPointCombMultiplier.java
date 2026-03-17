package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.math.raw.Nat;

/* JADX INFO: loaded from: classes11.dex */
public class FixedPointCombMultiplier extends AbstractECMultiplier {
    @Override // org.bouncycastle.math.ec.AbstractECMultiplier
    protected ECPoint multiplyPositive(ECPoint eCPoint, BigInteger bigInteger) {
        ECCurve curve = eCPoint.getCurve();
        if (bigInteger.bitLength() > FixedPointUtil.getCombSize(curve)) {
            throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
        }
        FixedPointPreCompInfo fixedPointPreCompInfoPrecompute = FixedPointUtil.precompute(eCPoint);
        ECLookupTable lookupTable = fixedPointPreCompInfoPrecompute.getLookupTable();
        int width = fixedPointPreCompInfoPrecompute.getWidth();
        int i = ((r1 + width) - 1) / width;
        ECPoint infinity = curve.getInfinity();
        int i2 = width * i;
        int[] iArrFromBigInteger = Nat.fromBigInteger(i2, bigInteger);
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            for (int i5 = (i2 - 1) - i3; i5 >= 0; i5 -= i) {
                int i6 = iArrFromBigInteger[i5 >>> 5] >>> (i5 & 31);
                i4 = ((i4 ^ (i6 >>> 1)) << 1) ^ i6;
            }
            infinity = infinity.twicePlus(lookupTable.lookup(i4));
        }
        return infinity.add(fixedPointPreCompInfoPrecompute.getOffset());
    }
}
