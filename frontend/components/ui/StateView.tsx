import styles from "./StateView.module.css";

type StateViewProps = {
  description?: string;
  title: string;
};

export function EmptyState({ description, title }: StateViewProps) {
  return <StateView description={description} title={title} tone="empty" />;
}

export function ErrorState({ description, title }: StateViewProps) {
  return <StateView description={description} title={title} tone="error" />;
}

export function LoadingState({ description, title }: StateViewProps) {
  return <StateView description={description} title={title} tone="loading" />;
}

function StateView({ description, title, tone }: StateViewProps & { tone: string }) {
  return (
    <div className={[styles.state, styles[tone]].join(" ")}>
      <strong>{title}</strong>
      {description ? <p>{description}</p> : null}
    </div>
  );
}
