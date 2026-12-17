package homework.h13;

public class VersionControl {

  private int firstBadVersion = 4;

  public boolean isBadVersion(int version) {
    return version >= firstBadVersion;
  }
}
