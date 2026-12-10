import { getStatus } from '../types/Status';

export function StatusBadge({ statusId }) {
	const { label, color } = getStatus(statusId);
	return (
		<span style={{
			backgroundColor: color,
			color: '#ffffff',
			padding: '4px 10px',
			borderRadius: '20px',
			fontSize: '0.75rem',
			fontWeight: 'bold',
			display: 'inline-block',
		}}>
	{label}
	</span>
);
}
