export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Appointment {
  id: string;
  limitAmount: number;
  riskBand: string;
  score?: number;
  branchCode: string;
  externalId: string;
  reasonCode?: string;
  productCode: string;
  note: string;
  attempts?: number;
  term: number;
  createdAt: string;
  feeAmount?: number;
  accountId: string;
  currency: string;
  active?: boolean;
  region: string;
  effectiveDate: string;
  customerId?: string;
  dueDate: string;
  updatedAt: string;
  approvedBy?: string;
  priority: number;
  status: string;
  expiryDate?: string;
  ratePercent: number;
  channel: string;
  reference?: string;
  amount: number;
}
