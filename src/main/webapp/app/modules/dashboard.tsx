import React, { useEffect, useState } from 'react';
import axios from 'axios';

type FleetStats = {
  total: number;
  operational: number;
  repair: number;
};

const Dashboard = () => {
  const [stats, setStats] = useState<FleetStats | null>(null);

  useEffect(() => {
    axios.get<FleetStats>('/api/reports/fleet').then(response => setStats(response.data));
  }, []);

  if (!stats) {
    return <div className="container mt-3">Загрузка дашборда...</div>;
  }

  return (
    <div className="container mt-3">
      <h3>Dashboard</h3>
      <div>Всего ТС: {stats.total}</div>
      <div>Исправных: {stats.operational}</div>
      <div>В ремонте: {stats.repair}</div>
    </div>
  );
};

export default Dashboard;
