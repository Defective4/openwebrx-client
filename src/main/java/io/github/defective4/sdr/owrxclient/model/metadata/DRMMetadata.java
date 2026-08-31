package io.github.defective4.sdr.owrxclient.model.metadata;

import java.util.Optional;

import com.google.gson.annotations.SerializedName;

public class DRMMetadata {

    public record DRMStatus(int io, int time, int frame, int fac, int sdc, int msc) {
    }

    public record DRMLevels(@SerializedName("if_level_db") float ifDb, @SerializedName("snr_db") float snr,
            @SerializedName("wmer_db") float wmer, @SerializedName("mer_db") float mer,
            @SerializedName("doppler_hz") float doppler, @SerializedName("delay_min_ms") float delayMinMs,
            @SerializedName("delay_max_ms") float delayMaxMs) {
    }

    public record DRMCoding(@SerializedName("sdc_qam") int sdc, @SerializedName("msc_qam") int msc,
            @SerializedName("protection_a") int protA, @SerializedName("protection_b") int protB) {
    }

    public record DRMServices(int audio, int data) {
    }

    public record DRMService(@SerializedName("id") String id, @SerializedName("label") String label,
            @SerializedName("is_audio") boolean audio, @SerializedName("audio_coding") int coding,
            @SerializedName("bitrate_kbps") float bitrate, @SerializedName("audio_mode") String audioMode,
            @SerializedName("protection_mode") String protectionMode, DRMLanguage language,
            @SerializedName("program_type") DRMProgramType programType) {
    }

    public record DRMLanguage(@SerializedName("fac_id") int id, String naem) {
    }

    public record DRMProgramType(int id, String name) {
    }

    public record DRMMedia(@SerializedName("program_guide") boolean programGuide, boolean journaline,
            boolean slideshow) {
    }

    public record DRMMode(int robustness, int bandwidth, @SerializedName("bandwidth_khz") float bandwidthKhz,
            int interleaver) {
    }

    private final DRMCoding coding;
    private final DRMMedia media;
    @SerializedName("drm_mode")
    private final DRMMode mode;
    @SerializedName("service_list")
    private final DRMService[] serviceList;
    private final DRMServices services;
    private final DRMLevels signal;
    private final DRMStatus status;
    private final Long timestamp;

    public DRMMetadata(Long timestamp, DRMStatus status, DRMLevels signal, DRMCoding coding, DRMServices services,
            DRMService[] serviceList, DRMMedia media, DRMMode mode) {
        this.timestamp = timestamp;
        this.status = status;
        this.signal = signal;
        this.coding = coding;
        this.services = services;
        this.serviceList = serviceList;
        this.media = media;
        this.mode = mode;
    }

    public Optional<DRMCoding> getCoding() {
        return Optional.ofNullable(coding);
    }

    public Optional<DRMMedia> getMedia() {
        return Optional.ofNullable(media);
    }

    public Optional<DRMMode> getMode() {
        return Optional.ofNullable(mode);
    }

    public Optional<DRMService[]> getServiceList() {
        return Optional.ofNullable(serviceList);
    }

    public Optional<DRMServices> getServices() {
        return Optional.ofNullable(services);
    }

    public Optional<DRMLevels> getSignal() {
        return Optional.ofNullable(signal);
    }

    public Optional<DRMStatus> getStatus() {
        return Optional.ofNullable(status);
    }

    public Optional<Long> getTimestamp() {
        return Optional.ofNullable(timestamp);
    }
}
