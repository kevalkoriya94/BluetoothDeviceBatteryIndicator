package com.bluetooth.device.battery.indicator.widget.ads;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.ConnectivityManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.appizona.yehiahd.fastsave.FastSave;
import com.bluetooth.device.battery.indicator.widget.R;
import com.facebook.ads.Ad;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;

import java.util.ArrayList;
import java.util.List;


public class AdmobAdsHelper {
    public static final String ADS_CONSENT_SET_KEY = "ADS_CONSENT_SET";
    public static final String EEA_USER_KEY = "EEA_USER";
    public static boolean is_show_open_ad = true;
    public static int showAdsNumberCount = 1;
    public static final String REMOVE_ADS_KEY = "REMOVE_ADS";
    public static final String REMOVE_ADS_PRODUCT_ID = "ad.free_remove.ads";

    public interface isMaybeLater {
        void isOk();
    }

    static Dialog dialog;

    public static boolean isOnline(Activity activity) {
        try {
            return ((ConnectivityManager) activity.getSystemService(Context.CONNECTIVITY_SERVICE)).getActiveNetworkInfo().isConnectedOrConnecting();
        } catch (Exception unused) {
            return false;
        }
    }


    public static void preloadAds(Activity activity) {
        MobileAds.initialize(activity, initializationStatus -> {
        });
        AudienceNetworkAds.initialize(activity);
        LoadAdMobInterstitialAd(activity);
    }


    public static void bannerAds(Context mContext, ViewGroup frameLayout, TextView adsspace) {
        adsspace.setVisibility(View.VISIBLE);
        showAdmobBanner(mContext, frameLayout, adsspace);
    }

    public static void nativeAds(Context mContext, ViewGroup frameLayout, TextView adsspace, NativeAdLayout native_banner_ad_container) {
        adsspace.setVisibility(View.VISIBLE);
        showAdmobNative(mContext, frameLayout, adsspace, native_banner_ad_container);
    }

    public static void smallnativeAds(Context mContext, ViewGroup frameLayout, TextView adsspace, NativeAdLayout native_banner_ad_container) {
        adsspace.setVisibility(View.VISIBLE);
        loadgoogleSmallNative(mContext, frameLayout, adsspace, native_banner_ad_container, 1);
    }

    public static void showAdmobBanner(final Context context, final ViewGroup linearLayout1, TextView adsspace) {
        final AdView adView = new AdView(context);
        adView.setVisibility(View.VISIBLE);
        adView.setEnabled(true);
        adView.setAdUnitId(FastSave.getInstance().getString("BANNER", ""));
        linearLayout1.setVisibility(View.VISIBLE);
        linearLayout1.removeAllViews();
        linearLayout1.addView(adView);
        loadBanner((Activity) context, adView);
        adView.setAdListener(new com.google.android.gms.ads.AdListener() {
            public void onAdClicked() {
                super.onAdClicked();
            }

            public void onAdLoaded() {
                try {
                    adsspace.setVisibility(View.VISIBLE);
                    linearLayout1.removeAllViews();
                    linearLayout1.addView(adView);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                adsspace.setVisibility(View.GONE);
                com.facebook.ads.AdView adView = new com.facebook.ads.AdView(context,
                        FastSave.getInstance().getString("FBBANNER", ""), com.facebook.ads.AdSize.BANNER_HEIGHT_50);
                linearLayout1.addView(adView);
                adView.loadAd(adView.buildLoadAdConfig().withAdListener(new com.facebook.ads.AdListener() {
                    @Override
                    public void onError(Ad ad, com.facebook.ads.AdError adError) {
                        adsspace.setVisibility(View.GONE);
                        Log.e("TAG", "onError: " + adError.getErrorMessage());
                    }

                    @Override
                    public void onAdLoaded(Ad ad) {
                        adsspace.setVisibility(View.VISIBLE);
                    }

                    @Override
                    public void onAdClicked(Ad ad) {
                    }

                    @Override
                    public void onLoggingImpression(Ad ad) {
                    }
                }).build());
            }

            public void onAdOpened() {
            }

            public void onAdClosed() {
            }
        });
    }

    private static void loadBanner(Activity context, AdView adView) {
        AdRequest adRequest = new AdRequest.Builder().build();
        AdSize adSize = getAdSize(context);
        adView.setAdSize(adSize);
        adView.loadAd(adRequest);
    }

    private static AdSize getAdSize(Activity context) {
        Display display = context.getWindowManager().getDefaultDisplay();
        DisplayMetrics outMetrics = new DisplayMetrics();
        display.getMetrics(outMetrics);
        float widthPixels = outMetrics.widthPixels;
        float density = outMetrics.density;
        int adWidth = (int) (widthPixels / density);
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adWidth);
    }

    public static void showAdmobSQBanner(final Context context, TextView adsspace, final ViewGroup linearLayout1) {
        final AdView adView = new AdView(context);
        adView.setVisibility(View.VISIBLE);
        adView.setEnabled(true);
        adView.setAdUnitId(FastSave.getInstance().getString("BANNER", ""));
        linearLayout1.setVisibility(View.VISIBLE);
        linearLayout1.removeAllViews();
        linearLayout1.addView(adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.setAdSize(AdSize.MEDIUM_RECTANGLE);
        adView.loadAd(adRequest);
        adView.setAdListener(new com.google.android.gms.ads.AdListener() {
            public void onAdClicked() {
                super.onAdClicked();
            }

            public void onAdLoaded() {
                try {
                    adsspace.setVisibility(View.VISIBLE);
                    linearLayout1.removeAllViews();
                    linearLayout1.addView(adView);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                adsspace.setVisibility(View.GONE);
                com.facebook.ads.AdView adView = new com.facebook.ads.AdView(context,
                        FastSave.getInstance().getString("FBBANNER", ""), com.facebook.ads.AdSize.BANNER_HEIGHT_50);
                linearLayout1.addView(adView);
                adView.loadAd(adView.buildLoadAdConfig().withAdListener(new com.facebook.ads.AdListener() {
                    @Override
                    public void onError(Ad ad, com.facebook.ads.AdError adError) {
                        Log.e("TAG", "onError: " + adError.getErrorMessage());
                        adsspace.setVisibility(View.GONE);
                    }

                    @Override
                    public void onAdLoaded(Ad ad) {
                        adsspace.setVisibility(View.VISIBLE);
                    }

                    @Override
                    public void onAdClicked(Ad ad) {

                    }

                    @Override
                    public void onLoggingImpression(Ad ad) {

                    }
                }).build());
            }

            public void onAdOpened() {
            }

            public void onAdClosed() {
            }
        });
    }

    public static void showAdmobNative(Context context, ViewGroup frameLayout, TextView adsspace, NativeAdLayout nativeAdLayout) {
        String adInter = FastSave.getInstance().getString("NATIVE", "");
        AdLoader.Builder builder = new AdLoader.Builder(context, adInter)
                .forNativeAd(nativeAd -> {
                    NativeAdView adView = (NativeAdView) ((Activity) context).getLayoutInflater()
                            .inflate(R.layout.view_native_ad_layout, null);
                    populateUnifiedNativeAdView(nativeAd, adView, false);
                    frameLayout.removeAllViews();
                    frameLayout.addView(adView);
                });

        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                Log.e("TAG", "onAdFailedToLoad: " + loadAdError.getMessage());
                super.onAdFailedToLoad(loadAdError);
                nativeAdLayout.setVisibility(View.VISIBLE);
                frameLayout.setVisibility(View.GONE);
                loadNativeAd(context, frameLayout, adsspace, nativeAdLayout);
            }

            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
                nativeAdLayout.setVisibility(View.GONE);
                frameLayout.setVisibility(View.VISIBLE);
            }
        }).build();

        adLoader.loadAd(new AdRequest.Builder().build());
    }

    public static void loadgoogleSmallNative(Context mContext, ViewGroup frameLayout, TextView adsspace, NativeAdLayout nativeAdLayout, int which) {
        String adInter = FastSave.getInstance().getString("NATIVE", "");
        AdLoader.Builder builder = new AdLoader.Builder(mContext, adInter)
                .forNativeAd(nativeAd -> {
                    int i;
                    i = R.layout.view_small_native_ad_layout;
                    NativeAdView adView = (NativeAdView) ((Activity) mContext).getLayoutInflater()
                            .inflate(i, null);
                    populateUnifiedNativeAdView(nativeAd, adView, true);
                    frameLayout.removeAllViews();
                    frameLayout.addView(adView);
                });

        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                Log.e("TAG", "onAdFailedToLoad: " + loadAdError.getMessage());
                super.onAdFailedToLoad(loadAdError);
                nativeAdLayout.setVisibility(View.VISIBLE);
                frameLayout.setVisibility(View.GONE);
                loadNativeAd(mContext, frameLayout, adsspace, nativeAdLayout);
                adsspace.setVisibility(View.GONE);
            }

            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
                adsspace.setVisibility(View.VISIBLE);
                nativeAdLayout.setVisibility(View.GONE);
                frameLayout.setVisibility(View.VISIBLE);
            }
        }).build();

        adLoader.loadAd(new AdRequest.Builder().build());
    }

    private static void populateUnifiedNativeAdView(NativeAd nativeAd, NativeAdView adView, boolean isSmall) {
        if (!isSmall) {
            adView.setMediaView(adView.findViewById(R.id.ad_media));
            adView.getMediaView().setMediaContent(nativeAd.getMediaContent());
            adView.setStoreView(adView.findViewById(R.id.ad_store));
        }

        // Set other ad assets.
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
        adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));

        ((TextView) adView.getHeadlineView()).setText(nativeAd.getHeadline());

        if (nativeAd.getBody() == null) {
            adView.getBodyView().setVisibility(View.INVISIBLE);
        } else {
            adView.getBodyView().setVisibility(View.VISIBLE);
            ((TextView) adView.getBodyView()).setText(nativeAd.getBody());
        }

        if (nativeAd.getCallToAction() == null) {
            adView.getCallToActionView().setVisibility(View.INVISIBLE);
        } else {
            adView.getCallToActionView().setVisibility(View.VISIBLE);
            ((TextView) adView.getCallToActionView()).setText(nativeAd.getCallToAction());
        }

        if (nativeAd.getIcon() == null) {
            adView.getIconView().setVisibility(View.GONE);
        } else {
            ((ImageView) adView.getIconView()).setImageDrawable(
                    nativeAd.getIcon().getDrawable());
            adView.getIconView().setVisibility(View.VISIBLE);
        }


        if (nativeAd.getStarRating() == null) {
            adView.getStarRatingView().setVisibility(View.INVISIBLE);
        } else {
            ((RatingBar) adView.getStarRatingView()).setRating(nativeAd.getStarRating().floatValue());
            adView.getStarRatingView().setVisibility(View.VISIBLE);
        }

        if (nativeAd.getAdvertiser() == null) {
            adView.getAdvertiserView().setVisibility(View.INVISIBLE);
        } else {
            ((TextView) adView.getAdvertiserView()).setText(nativeAd.getAdvertiser());
            adView.getAdvertiserView().setVisibility(View.VISIBLE);
        }

        adView.setNativeAd(nativeAd);
    }

    private static com.facebook.ads.NativeAd nativeAd;

    public static void loadNativeAd(Context context, ViewGroup frameLayout, TextView adsspace, NativeAdLayout nativeAdLayout) {
        nativeAd = new com.facebook.ads.NativeAd(context, FastSave.getInstance().getString("FBNATIVE", ""));

        NativeAdListener nativeAdListener = new NativeAdListener() {
            @Override
            public void onMediaDownloaded(Ad ad) {

            }

            @Override
            public void onError(Ad ad, com.facebook.ads.AdError adError) {
                adsspace.setVisibility(View.GONE);
                frameLayout.setVisibility(View.VISIBLE);
                nativeAdLayout.setVisibility(View.GONE);
                bannerAds(context, frameLayout, adsspace);
            }

            @Override
            public void onAdLoaded(Ad ad) {
                adsspace.setVisibility(View.VISIBLE);
                frameLayout.setVisibility(View.GONE);
                nativeAdLayout.setVisibility(View.VISIBLE);
                // Race condition, load() called again before last ad was displayed
                if (nativeAd == null || nativeAd != ad) {
                    return;
                }
                // Inflate Native Ad into Container
                inflateAd(context, nativeAd, nativeAdLayout);
            }

            @Override
            public void onAdClicked(Ad ad) {

            }

            @Override
            public void onLoggingImpression(Ad ad) {

            }
        };

        // Request an ad
        nativeAd.loadAd(
                nativeAd.buildLoadAdConfig()
                        .withAdListener(nativeAdListener)
                        .build());
    }

    private static void inflateAd(Context context, com.facebook.ads.NativeAd nativeAd, NativeAdLayout nativeAdLayout) {

        nativeAd.unregisterView();
        View inflate = LayoutInflater.from(context).inflate(R.layout.view_custom_small_native, null);
        nativeAdLayout.addView(inflate);
        RelativeLayout relativeLayout = inflate.findViewById(R.id.ad_choices_container);
        AdOptionsView adOptionsView = new AdOptionsView(context, nativeAd, inflate.findViewById(R.id.nativview));
        relativeLayout.removeAllViews();
        int i = 0;
        relativeLayout.addView(adOptionsView, 0);
        TextView textView = inflate.findViewById(R.id.native_ad_title);
        TextView textView2 = inflate.findViewById(R.id.native_ad_social_context);
        TextView textView3 = inflate.findViewById(R.id.native_ad_sponsored_label);
        MediaView mediaView = inflate.findViewById(R.id.native_icon_view);
        TextView button = inflate.findViewById(R.id.native_ad_call_to_action);
        button.setText(nativeAd.getAdCallToAction());
        if (!nativeAd.hasCallToAction()) {
            i = 4;
        }
        button.setVisibility(i);
        textView.setText(nativeAd.getAdvertiserName());
        textView2.setText(nativeAd.getAdSocialContext());
        textView3.setText(nativeAd.getSponsoredTranslation());
        ArrayList arrayList = new ArrayList();
        arrayList.add(textView);
        arrayList.add(button);
        nativeAd.registerViewForInteraction(inflate, mediaView, (List<View>) arrayList);
    }


    static InterstitialAd ad_mob_interstitial;
    static AdRequest interstitial_adRequest;

    public static void LoadAdMobInterstitialAd(Context context) {
        LoadFBInterstitialAd(context);
        try {
            String adInter = FastSave.getInstance().getString("INTER", "");
            interstitial_adRequest = new AdRequest.Builder().build();

            InterstitialAd.load(context, adInter, interstitial_adRequest, new InterstitialAdLoadCallback() {
                @Override
                public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                    ad_mob_interstitial = interstitialAd;
                    Log.e("TAG", "onAdLoaded: ");
                }

                @Override
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    ad_mob_interstitial = null;
                    LoadFBInterstitialAd(context);
                    Log.e("TAG", "onAdFailedToLoad: " + loadAdError.getMessage());
                }
            });
        } catch (Exception e) {
            Log.e("TAG", "Exception: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void ShowFullAds(final Context context) {
        if (ad_mob_interstitial != null) {
            ad_mob_interstitial.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError adError) {
                    Log.e("TAG", "onAdFailedToShowFullScreenContent: " + adError.getMessage());
                }

                @Override
                public void onAdDismissedFullScreenContent() {
                    LoadAdMobInterstitialAd(context);
                }

                @Override
                public void onAdShowedFullScreenContent() {
                    ad_mob_interstitial = null;
                }
            });
        } else {
            LoadFBInterstitialAd(context);
        }

        int i = showAdsNumberCount + 1;
        showAdsNumberCount = i;
        int click = FastSave.getInstance().getInt("CLICK", 1);
        Log.e("TAG", "ShowFullAds: i " + i);
        Log.e("TAG", "ShowFullAds: " + click);
        if (click < showAdsNumberCount) {
            if (ad_mob_interstitial != null) {
                ad_mob_interstitial.show((Activity) context);
            } else {
                if (interstitialAd != null && interstitialAd.isAdLoaded()) {
                    interstitialAd.show();
                }
            }
            showAdsNumberCount = 0;
        }
        is_show_open_ad = false;
    }

    private static com.facebook.ads.InterstitialAd interstitialAd;

    public static void LoadFBInterstitialAd(Context context) {
        try {
            interstitialAd = new com.facebook.ads.InterstitialAd(context, FastSave.getInstance().getString("FBINTER", ""));
            // Create listeners for the Interstitial Ad
            InterstitialAdListener interstitialAdListener = new InterstitialAdListener() {
                @Override
                public void onInterstitialDisplayed(Ad ad) {
                    // Interstitial ad displayed callback
                    Log.e("TAG", "Interstitial ad displayed.");
                }

                @Override
                public void onInterstitialDismissed(Ad ad) {
                    // Interstitial dismissed callback
                    Log.e("TAG", "Interstitial ad dismissed.");
                }

                @Override
                public void onError(Ad ad, com.facebook.ads.AdError adError) {
                    // Ad error callback
                    Log.e("TAG", "Interstitial ad failed to load: " + adError.getErrorMessage());
                }

                @Override
                public void onAdLoaded(Ad ad) {
                    // Interstitial ad is loaded and ready to be displayed
                    Log.d("TAG", "Interstitial ad is loaded and ready to be displayed!");
                }

                @Override
                public void onAdClicked(Ad ad) {
                    // Ad clicked callback
                    Log.d("TAG", "Interstitial ad clicked!");
                }

                @Override
                public void onLoggingImpression(Ad ad) {
                    // Ad impression logged callback
                    Log.d("TAG", "Interstitial ad impression logged!");
                }
            };
            interstitialAd.loadAd(
                    interstitialAd.buildLoadAdConfig()
                            .withAdListener(interstitialAdListener)
                            .build());
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }
}
