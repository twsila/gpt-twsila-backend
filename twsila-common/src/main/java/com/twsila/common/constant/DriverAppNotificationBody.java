package com.twsila.common.constant;

public class DriverAppNotificationBody {
    public static final String OFFER_ADDED = "New offer has been added to your trip";
    public static final String OFFER_ACCEPTED = "Offer Has been Accepted";
    public static final String TRIP_STATUS_UPDATED = "Trip has been paid";
    public static String getAcquisitionRequestSentBody(String boName) {
        return String.format("%s sent you an acquisition request!", boName);
    }
}
