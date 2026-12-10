import { STATUS_OPTIONS } from '../types/Status';

export default function SearchPanel({ filters, onChange }) {
	return (
		<div className="row g-3 mb-4 align-items-end">
			<div className="col-md-6">
				<label className="form-label fw-bold">Search</label>
				<input type="text" className="form-control" placeholder="Search company, title, etc..."
					value={filters.text}
					onChange={(e) => onChange({ ...filters, text: e.target.value })}
				/>
			</div>

			<div className="col-md-4">
				<label className="form-label fw-bold">Status</label>
				<select className="form-select"
					value={filters.statusId}
					onChange={(e) => onChange({ ...filters, statusId: e.target.value })}>
					<option value="">All Statuses</option>
					{STATUS_OPTIONS.map((opt) => (
						<option key={opt.value} value={opt.value}>
							{opt.label}
						</option>
					))}
				</select>
			</div>

				<div className="col-md-1">
					<button className="btn btn-outline-secondary w-100" onClick={() => onChange({ text: "", statusId: "" })}>
						Reset
					</button>
				</div>
			</div>
	);
}
