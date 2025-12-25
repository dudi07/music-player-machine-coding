package musicPlayer.managers;

import musicPlayer.strategy.CustomQueuePlayStrategy;
import musicPlayer.strategy.PlayStrategy;
import musicPlayer.strategy.RandomPlayStrategy;
import musicPlayer.strategy.SequencePlayStrategy;
import musicPlayer.enums.PlayStrategyType;

public class StrategyManager {
    private static StrategyManager instance;
    private SequencePlayStrategy sequentialStrategy;
    private RandomPlayStrategy randomStrategy;
    private CustomQueuePlayStrategy customQueueStrategy;

    private StrategyManager() {
        sequentialStrategy = new SequencePlayStrategy();
        randomStrategy = new RandomPlayStrategy();
        customQueueStrategy = new CustomQueuePlayStrategy();
    }

    public static synchronized StrategyManager getInstance() {
        if (instance == null) {
            instance = new StrategyManager();
        }
        return instance;
    }

    public PlayStrategy getStrategy(PlayStrategyType type) {
        switch (type) {
            case SEQUENTIAL:
                return sequentialStrategy;
            case RANDOM:
                return randomStrategy;
            case CUSTOM_QUEUE:
                return customQueueStrategy;
            default:
                throw new IllegalArgumentException("Invalid strategy type: " + type);
        }
    }
}
