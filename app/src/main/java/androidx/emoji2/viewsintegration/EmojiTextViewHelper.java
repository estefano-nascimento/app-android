package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class EmojiTextViewHelper {
    public final HelperInternal ColorUtils;

    public EmojiTextViewHelper(TextView textView) {
        this(textView, true);
    }

    public EmojiTextViewHelper(TextView textView, boolean z) {
        Preconditions.IsEnabledMessageCompanion(textView, "textView cannot be null");
        if (!z) {
            this.ColorUtils = new SkippingHelper19(textView);
        } else {
            this.ColorUtils = new HelperInternal19(textView);
        }
    }

    public static class HelperInternal {
        public void ColorUtilsCompanion(boolean z) {
        }

        public InputFilter[] ColorUtilsCompanion(InputFilter[] inputFilterArr) {
            return inputFilterArr;
        }

        public TransformationMethod FlutterError(TransformationMethod transformationMethod) {
            return transformationMethod;
        }

        public boolean IsEnabledMessage() {
            return false;
        }

        public void IsEnabledMessageCompanion() {
        }

        public void IsEnabledMessageCompanion(boolean z) {
        }

        HelperInternal() {
        }
    }

    static class SkippingHelper19 extends HelperInternal {
        private final HelperInternal19 FlutterError;

        SkippingHelper19(TextView textView) {
            this.FlutterError = new HelperInternal19(textView);
        }

        private boolean ColorUtils() {
            return !EmojiCompat.IsEnabledMessage();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public void IsEnabledMessageCompanion() {
            if (ColorUtils()) {
                return;
            }
            this.FlutterError.IsEnabledMessageCompanion();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public InputFilter[] ColorUtilsCompanion(InputFilter[] inputFilterArr) {
            return ColorUtils() ? inputFilterArr : this.FlutterError.ColorUtilsCompanion(inputFilterArr);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public TransformationMethod FlutterError(TransformationMethod transformationMethod) {
            return ColorUtils() ? transformationMethod : this.FlutterError.FlutterError(transformationMethod);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public void ColorUtilsCompanion(boolean z) {
            if (ColorUtils()) {
                return;
            }
            this.FlutterError.ColorUtilsCompanion(z);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public void IsEnabledMessageCompanion(boolean z) {
            if (ColorUtils()) {
                this.FlutterError.IsEnabledMessage(z);
            } else {
                this.FlutterError.IsEnabledMessageCompanion(z);
            }
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public boolean IsEnabledMessage() {
            return this.FlutterError.IsEnabledMessage();
        }
    }

    static class HelperInternal19 extends HelperInternal {
        private final TextView ColorUtils;
        private boolean FlutterError = true;
        private final EmojiInputFilter IsEnabledMessageCompanion;

        HelperInternal19(TextView textView) {
            this.ColorUtils = textView;
            this.IsEnabledMessageCompanion = new EmojiInputFilter(textView);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public void IsEnabledMessageCompanion() {
            this.ColorUtils.setTransformationMethod(FlutterError(this.ColorUtils.getTransformationMethod()));
        }

        private void ColorUtils() {
            this.ColorUtils.setFilters(ColorUtilsCompanion(this.ColorUtils.getFilters()));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public InputFilter[] ColorUtilsCompanion(InputFilter[] inputFilterArr) {
            if (!this.FlutterError) {
                return ColorUtils(inputFilterArr);
            }
            return IsEnabledMessage(inputFilterArr);
        }

        private InputFilter[] IsEnabledMessage(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.IsEnabledMessageCompanion) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.IsEnabledMessageCompanion;
            return inputFilterArr2;
        }

        private InputFilter[] ColorUtils(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArrayIsEnabledMessageCompanion = IsEnabledMessageCompanion(inputFilterArr);
            if (sparseArrayIsEnabledMessageCompanion.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayIsEnabledMessageCompanion.size()];
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (sparseArrayIsEnabledMessageCompanion.indexOfKey(i2) < 0) {
                    inputFilterArr2[i] = inputFilterArr[i2];
                    i++;
                }
            }
            return inputFilterArr2;
        }

        private SparseArray<InputFilter> IsEnabledMessageCompanion(InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof EmojiInputFilter) {
                    sparseArray.put(i, inputFilter);
                }
            }
            return sparseArray;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public TransformationMethod FlutterError(TransformationMethod transformationMethod) {
            if (this.FlutterError) {
                return IsEnabledMessageCompanion(transformationMethod);
            }
            return ColorUtilsCompanion(transformationMethod);
        }

        private TransformationMethod ColorUtilsCompanion(TransformationMethod transformationMethod) {
            return transformationMethod instanceof EmojiTransformationMethod ? ((EmojiTransformationMethod) transformationMethod).ColorUtils : transformationMethod;
        }

        private TransformationMethod IsEnabledMessageCompanion(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof EmojiTransformationMethod) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new EmojiTransformationMethod(transformationMethod);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public void ColorUtilsCompanion(boolean z) {
            if (z) {
                IsEnabledMessageCompanion();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public void IsEnabledMessageCompanion(boolean z) {
            this.FlutterError = z;
            IsEnabledMessageCompanion();
            ColorUtils();
        }

        void IsEnabledMessage(boolean z) {
            this.FlutterError = z;
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        public boolean IsEnabledMessage() {
            return this.FlutterError;
        }
    }
}
