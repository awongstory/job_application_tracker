import { useEffect, useState, useMemo } from 'react';
import { appService } from '../services/appService.ts';
import DataTable, { type TableColumn } from 'react-data-table-component';
import { STATUS_OPTIONS } from '../types/Status.js';
import { StatusBadge } from './StatusBadge';
import { FaTrash } from 'react-icons/fa';
import type { Application } from '../types/Application.js';
import { ApplicationExpandedRow } from './ApplicationExpandedRow';
import SearchPanel from './SearchPanel';
import './Dashboard.css';

export default function Dashboard() {
  const [applications, setApplications] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [filters, setFilters] = useState({ text: "", statusId: "" });
  const [refreshKey, setRefreshKey] = useState(0);

  useEffect(() => {
    appService.getAllApplications()
        .then(setApplications)
        .catch((error) => setError(error.message))
      .finally(() => setLoading(false));
  }, []);

  const handleDelete = async (applicationId: number) => {
    try {
      await appService.deleteApplication(applicationId);
      setApplications((prev) => prev.filter((a) => a.applicationId !== applicationId));
      setRefreshKey((prev) => prev + 1);
    } catch (err) {
      console.error('Failed to delete application', err);
    }
  };

  const handleCellEdit = async (row: Application,
                                value: string,
                                column: TableColumn<Application> ) => {
    const field = column.id as keyof Application;
    const updated = { ...row, [field]: value };

    try {
      await appService.saveApplication(updated);
      setApplications((prev) =>
        prev.map((a) => (a.applicationId === row.applicationId) ? updated : a));
    } catch (error) {
      console.error('Failed to save', error);
    }
  }

  var filteredApplications = useMemo(() => {
    const text = filters.text.trim().toLowerCase();
    return applications.filter((application) => {
      const matchesText =
        !text
        || application.companyName.toLowerCase().includes(text)
        || application.jobTitle.toLowerCase().includes(text);
      const matchesStatus =
        filters.statusId === "" || application.statusId === Number(filters.statusId);

      return matchesText && matchesStatus;
    });
  }, [applications, filters]);

  const columns = useMemo(() => [
    { id: 'applicationId', name: 'ID', selector: row => row.applicationId, sortable: true, minWidth: '65px' },
    { name: 'Date', selector: row => row.date, sortable: true },
    { name: 'Company', selector: row => row.companyName, sortable: true,
      sortFunction: (rowA, rowB) => {
        const a = rowA.companyName || '';
        const b = rowB.companyName || '';
        return a.localeCompare(b, "en", {sensitivity: 'base'});
      },
    },
    { id: 'jobTitle', name: 'Job Title', selector: row => row.jobTitle, editable: true, wrap: true,
      onCellEdit: (row, value, column) => handleCellEdit(row, value, column),
    },
    { id: 'statusId',
      name: 'Status', selector: row => row.statusId,
      editor: {
        type: 'select',
        options: STATUS_OPTIONS.map((option) => ({
          value: String(option.value),
          label: option.label,
          })),
      },
      sortable: true,
      center: true,
      cell: (row) => <StatusBadge statusId={ row.statusId} />,
      onCellEdit: (row, value, column) => handleCellEdit(row, value, column),
      minWidth: "150px",
    },
    { name: 'YOE', selector: row => row.yearsOfExperience, center: true },
    {
      id: 'minPay',
      name: 'Min Comp',
      selector: row => row.minPay,
      format: row => row.minPay? `$${row.minPay}k` : '',
      center: true,
      editable: true,
      onCellEdit: (row, value, column) => handleCellEdit(row, value, column)
    },
    {
      id: 'maxPay',
      name: 'Max Comp',
      selector: row => row.maxPay,
      format: row => row.maxPay? `$${row.maxPay}k` : '',
      center: true,
      editable: true,
      onCellEdit: (row, value, column) => handleCellEdit(row, value, column)
    },
    { name: 'Method',
      selector: row => row.method,
      center: true,
      minWidth: '90px'
    },
    { id: 'postingLink',
      name: 'Link',
      selector: row => row.postingLink,
      center: true,
      minWidth: '90px',
      editable: true,
      onCellEdit: (row, value, column) => handleCellEdit(row, value, column),
      cell: (row) => row.postingLink ?
        <a href={row.postingLink} target="_blank" className="dashboard-link">
          link
        </a> : null
    },
    { name: 'Login',
      selector: row => row.loginLink,
      center: true,
      minWidth: '90px',
      editable: true,
      onCellEdit: (row, value, column) => handleCellEdit(row, value, column),
      cell: (row) => row.loginLink ?
        <a href={row.loginLink} target="_blank" className="dashboard-link">
          link
        </a> : null
    },
    { name: 'Resume',
      center: true,
      selector: row => row.resume?.fileName,
      cell: (row) => row.resume ?
        <a href={`/api/applications/resumes/${row.resume.resumeId}/file`}
           target="_blank"
           rel="noopener noreferrer"
           className="dashboard-link">
          {row.resume.fileName}
        </a> : null
    },
    { name: 'Actions',
      center: true,
      button: true,
      cell: (row) => (
      <div className="action-buttons">
        <button type="button" onClick={() => handleDelete(row.applicationId)} className="icon-button text-danger">
          <FaTrash />
        </button>
      </div>
      ) }
  ], []);

  if (loading) return <div className="text-center mt-5"><div className="spinner-border text-primary" role="status"></div><p>Loading data...</p></div>;
  if (error) return <div className="alert alert-danger m-5">{error}</div>;

  return (
    <div className="card shadow-sm">
      <div className="card-header bg-white py-3">
        <h5 className="mb-0 text-primary">Applications Dashboard</h5>
      </div>
      <div className="card-body">
        <SearchPanel filters={filters} onChange={setFilters} />
        <div className="table-responsive">
          <DataTable
            key={refreshKey}
            columns={columns}
            data={filteredApplications}
            expandableRows
            expandableRowsComponent={ApplicationExpandedRow}
            pagination
            paginationPerPage={10}
            progressPending={loading}
            defaultSortFieldId="applicationId"
            defaultSortAsc={false}
            columnSeparator
            ></DataTable>
        </div>
      </div>
    </div>
  );
};
