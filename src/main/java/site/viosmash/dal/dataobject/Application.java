package site.viosmash.dal.dataobject;

public class Application extends BaseEntity{

    private Job job;

    private User user;

    private String introduction;

    private String cvUrl;

    public ApplicationStatus status;

    public static enum ApplicationStatus {
        PENDING,
        SAW,
    }
}
