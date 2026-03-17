package android.support.v4.media;

import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new Parcelable.Creator<RatingCompat>() { // from class: android.support.v4.media.RatingCompat.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public RatingCompat createFromParcel(Parcel parcel) {
            return new RatingCompat(parcel.readInt(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public RatingCompat[] newArray(int i) {
            return new RatingCompat[i];
        }
    };
    public static final int RATING_3_STARS = 3;
    public static final int RATING_4_STARS = 4;
    public static final int RATING_5_STARS = 5;
    public static final int RATING_HEART = 1;
    public static final int RATING_NONE = 0;
    private static final float RATING_NOT_RATED = -1.0f;
    public static final int RATING_PERCENTAGE = 6;
    public static final int RATING_THUMB_UP_DOWN = 2;
    private static final String TAG = "Rating";
    private Object mRatingObj;
    private final int mRatingStyle;
    private final float mRatingValue;

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface StarStyle {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Style {
    }

    RatingCompat(int i, float f) {
        this.mRatingStyle = i;
        this.mRatingValue = f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.mRatingStyle);
        sb.append(" rating=");
        float f = this.mRatingValue;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mRatingStyle);
        parcel.writeFloat(this.mRatingValue);
    }

    public static RatingCompat IsEnabledMessage(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return new RatingCompat(i, -1.0f);
            default:
                return null;
        }
    }

    public static RatingCompat IsEnabledMessageCompanion(boolean z) {
        return new RatingCompat(1, z ? 1.0f : 0.0f);
    }

    public static RatingCompat FlutterError(boolean z) {
        return new RatingCompat(2, z ? 1.0f : 0.0f);
    }

    public static RatingCompat IsEnabledMessage(int i, float f) {
        float f2;
        if (i == 3) {
            f2 = 3.0f;
        } else if (i == 4) {
            f2 = 4.0f;
        } else {
            if (i != 5) {
                return null;
            }
            f2 = 5.0f;
        }
        if (f < 0.0f || f > f2) {
            return null;
        }
        return new RatingCompat(i, f);
    }

    public static RatingCompat ColorUtils(float f) {
        if (f < 0.0f || f > 100.0f) {
            return null;
        }
        return new RatingCompat(6, f);
    }

    public static RatingCompat ColorUtilsCompanion(Object obj) {
        RatingCompat ratingCompatIsEnabledMessage = null;
        if (obj != null) {
            Rating rating = (Rating) obj;
            int iColorUtils = Api19Impl.ColorUtils(rating);
            if (Api19Impl.ColorUtilsCompanion(rating)) {
                switch (iColorUtils) {
                    case 1:
                        ratingCompatIsEnabledMessage = IsEnabledMessageCompanion(Api19Impl.IsEnabledMessage(rating));
                        break;
                    case 2:
                        ratingCompatIsEnabledMessage = FlutterError(Api19Impl.ToggleMessage(rating));
                        break;
                    case 3:
                    case 4:
                    case 5:
                        ratingCompatIsEnabledMessage = IsEnabledMessage(iColorUtils, Api19Impl.FlutterError(rating));
                        break;
                    case 6:
                        ratingCompatIsEnabledMessage = ColorUtils(Api19Impl.IsEnabledMessageCompanion(rating));
                        break;
                    default:
                        return null;
                }
            } else {
                ratingCompatIsEnabledMessage = IsEnabledMessage(iColorUtils);
            }
            ratingCompatIsEnabledMessage.mRatingObj = obj;
        }
        return ratingCompatIsEnabledMessage;
    }

    static class Api19Impl {
        private Api19Impl() {
        }

        static int ColorUtils(Rating rating) {
            return rating.getRatingStyle();
        }

        static boolean ColorUtilsCompanion(Rating rating) {
            return rating.isRated();
        }

        static boolean IsEnabledMessage(Rating rating) {
            return rating.hasHeart();
        }

        static boolean ToggleMessage(Rating rating) {
            return rating.isThumbUp();
        }

        static float FlutterError(Rating rating) {
            return rating.getStarRating();
        }

        static float IsEnabledMessageCompanion(Rating rating) {
            return rating.getPercentRating();
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.mRatingStyle;
    }
}
