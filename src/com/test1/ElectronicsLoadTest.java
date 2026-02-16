package com.test1;

public class ElectronicsLoadTest {
	private long loadTestId;
	private long osId;
	private String testName;
	private String testType;
	private long totalVirtualUsers;
	private long concurrentUsers;
	private long requestsPerSecond;
	private long avgResponseTimeMs;
	private long maxResponseTimeMs;
	private long errorRatePercent;
	private long throughputMbps;
	private String testStartTime;
	private String testEndTime;

	public ElectronicsLoadTest() {

	}

	public ElectronicsLoadTest(long loadTestId, long osId, String testName, String testType, long totalVirtualUsers,
			long concurrentUsers, long requestsPerSecond, long avgResponseTimeMs, long maxResponseTimeMs,
			long errorRatePercent, long throughputMbps, String testStartTime, String testEndTime) {
		super();
		this.loadTestId = loadTestId;
		this.osId = osId;
		this.testName = testName;
		this.testType = testType;
		this.totalVirtualUsers = totalVirtualUsers;
		this.concurrentUsers = concurrentUsers;
		this.requestsPerSecond = requestsPerSecond;
		this.avgResponseTimeMs = avgResponseTimeMs;
		this.maxResponseTimeMs = maxResponseTimeMs;
		this.errorRatePercent = errorRatePercent;
		this.throughputMbps = throughputMbps;
		this.testStartTime = testStartTime;
		this.testEndTime = testEndTime;
	}

	public long getLoadTestId() {
		return loadTestId;
	}

	public void setLoadTestId(long loadTestId) {
		this.loadTestId = loadTestId;
	}

	public long getOsId() {
		return osId;
	}

	public void setOsId(long osId) {
		this.osId = osId;
	}

	public String getTestName() {
		return testName;
	}

	public void setTestName(String testName) {
		this.testName = testName;
	}

	public String getTestType() {
		return testType;
	}

	public void setTestType(String testType) {
		this.testType = testType;
	}

	public long getTotalVirtualUsers() {
		return totalVirtualUsers;
	}

	public void setTotalVirtualUsers(long totalVirtualUsers) {
		this.totalVirtualUsers = totalVirtualUsers;
	}

	public long getConcurrentUsers() {
		return concurrentUsers;
	}

	public void setConcurrentUsers(long concurrentUsers) {
		this.concurrentUsers = concurrentUsers;
	}

	public long getRequestsPerSecond() {
		return requestsPerSecond;
	}

	public void setRequestsPerSecond(long requestsPerSecond) {
		this.requestsPerSecond = requestsPerSecond;
	}

	public long getAvgResponseTimeMs() {
		return avgResponseTimeMs;
	}

	public void setAvgResponseTimeMs(long avgResponseTimeMs) {
		this.avgResponseTimeMs = avgResponseTimeMs;
	}

	public long getMaxResponseTimeMs() {
		return maxResponseTimeMs;
	}

	public void setMaxResponseTimeMs(long maxResponseTimeMs) {
		this.maxResponseTimeMs = maxResponseTimeMs;
	}

	public long getErrorRatePercent() {
		return errorRatePercent;
	}

	public void setErrorRatePercent(long errorRatePercent) {
		this.errorRatePercent = errorRatePercent;
	}

	public long getThroughputMbps() {
		return throughputMbps;
	}

	public void setThroughputMbps(long throughputMbps) {
		this.throughputMbps = throughputMbps;
	}

	public String getTestStartTime() {
		return testStartTime;
	}

	public void setTestStartTime(String testStartTime) {
		this.testStartTime = testStartTime;
	}

	public String getTestEndTime() {
		return testEndTime;
	}

	public void setTestEndTime(String testEndTime) {
		this.testEndTime = testEndTime;
	}

}
