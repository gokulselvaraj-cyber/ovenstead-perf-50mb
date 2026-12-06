export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Appointment {
  id: string;
  approvedBy: string;
  expiryDate: string;
  reasonCode?: string;
  score: number;
  limitAmount: number;
  ratePercent?: number;
  attempts: number;
  createdAt: string;
  productCode?: string;
  dueDate: string;
  updatedAt: string;
  note?: string;
  region: string;
  feeAmount: number;
  riskBand?: string;
  amount: number;
  status: string;
  reference?: string;
  active: boolean;
  branchCode: string;
  currency?: string;
  priority: number;
  term: number;
  externalId?: string;
  effectiveDate: string;
  channel: string;
  customerId?: string;
  accountId: string;
}
