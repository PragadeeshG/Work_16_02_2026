package com.test1;

public class ElectronicsGarbageCollection {
	private long gcId;
	private long osId;
	private long heapSizeMb;
	private long usedHeapMb;
	private long freeHeapMb;
	private long youngGenSizeMb;
	private long oldGenSizeMb;
	private long gcAlgorithm;
	private long totalGcRuns;
	private long lastGcDurationMs;
	private long avgGcDurationMs;
	private String gcTriggerReason;

	public ElectronicsGarbageCollection() {

	}

	public ElectronicsGarbageCollection(long gcId, long osId, long heapSizeMb, long usedHeapMb, long freeHeapMb,
			long youngGenSizeMb, long oldGenSizeMb, long gcAlgorithm, long totalGcRuns, long lastGcDurationMs,
			long avgGcDurationMs, String gcTriggerReason) {
		super();
		this.gcId = gcId;
		this.osId = osId;
		this.heapSizeMb = heapSizeMb;
		this.usedHeapMb = usedHeapMb;
		this.freeHeapMb = freeHeapMb;
		this.youngGenSizeMb = youngGenSizeMb;
		this.oldGenSizeMb = oldGenSizeMb;
		this.gcAlgorithm = gcAlgorithm;
		this.totalGcRuns = totalGcRuns;
		this.lastGcDurationMs = lastGcDurationMs;
		this.avgGcDurationMs = avgGcDurationMs;
		this.gcTriggerReason = gcTriggerReason;
	}

	public long getGcId() {
		return gcId;
	}

	public void setGcId(long gcId) {
		this.gcId = gcId;
	}

	public long getOsId() {
		return osId;
	}

	public void setOsId(long osId) {
		this.osId = osId;
	}

	public long getHeapSizeMb() {
		return heapSizeMb;
	}

	public void setHeapSizeMb(long heapSizeMb) {
		this.heapSizeMb = heapSizeMb;
	}

	public long getUsedHeapMb() {
		return usedHeapMb;
	}

	public void setUsedHeapMb(long usedHeapMb) {
		this.usedHeapMb = usedHeapMb;
	}

	public long getFreeHeapMb() {
		return freeHeapMb;
	}

	public void setFreeHeapMb(long freeHeapMb) {
		this.freeHeapMb = freeHeapMb;
	}

	public long getYoungGenSizeMb() {
		return youngGenSizeMb;
	}

	public void setYoungGenSizeMb(long youngGenSizeMb) {
		this.youngGenSizeMb = youngGenSizeMb;
	}

	public long getOldGenSizeMb() {
		return oldGenSizeMb;
	}

	public void setOldGenSizeMb(long oldGenSizeMb) {
		this.oldGenSizeMb = oldGenSizeMb;
	}

	public long getGcAlgorithm() {
		return gcAlgorithm;
	}

	public void setGcAlgorithm(long gcAlgorithm) {
		this.gcAlgorithm = gcAlgorithm;
	}

	public long getTotalGcRuns() {
		return totalGcRuns;
	}

	public void setTotalGcRuns(long totalGcRuns) {
		this.totalGcRuns = totalGcRuns;
	}

	public long getLastGcDurationMs() {
		return lastGcDurationMs;
	}

	public void setLastGcDurationMs(long lastGcDurationMs) {
		this.lastGcDurationMs = lastGcDurationMs;
	}

	public long getAvgGcDurationMs() {
		return avgGcDurationMs;
	}

	public void setAvgGcDurationMs(long avgGcDurationMs) {
		this.avgGcDurationMs = avgGcDurationMs;
	}

	public String getGcTriggerReason() {
		return gcTriggerReason;
	}

	public void setGcTriggerReason(String gcTriggerReason) {
		this.gcTriggerReason = gcTriggerReason;
	}

}
