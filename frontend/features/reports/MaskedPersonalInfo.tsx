import styles from "./MaskedPersonalInfo.module.css";

type MaskedPersonalInfoProps = {
  value: string;
};

export function MaskedPersonalInfo({ value }: MaskedPersonalInfoProps) {
  return (
    <div className={styles.maskedInfo}>
      <span>민감정보</span>
      <strong>{value}</strong>
    </div>
  );
}
