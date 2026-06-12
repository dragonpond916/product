import styles from "./CreditScoreGraph.module.css";

type CreditScoreGraphProps = {
  score: number;
};

export function CreditScoreGraph({ score }: CreditScoreGraphProps) {
  const scoreRatio = Math.min(Math.max(score / 1000, 0), 1);
  const scorePercent = Math.round(scoreRatio * 100);

  return (
    <div className={styles.scoreGraph}>
      <div className={styles.scoreLine}>
        <strong>{score}</strong>
        <span>/ 1000</span>
      </div>
      <div className={styles.track} aria-label={`신용점수 ${score}점`}>
        <div className={styles.bar} style={{ width: `${scorePercent}%` }} />
      </div>
    </div>
  );
}
