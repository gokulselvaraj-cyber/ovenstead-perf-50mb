export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface ControlTotal {
  id: string;
  productCode: string;
  currency: string;
  customerId?: string;
  reference: string;
  priority: number;
  channel?: string;
  region: string;
  accountId: string;
  score?: number;
  active: boolean;
  updatedAt: string;
  approvedBy?: string;
  ratePercent: number;
  attempts: number;
  limitAmount?: number;
  feeAmount: number;
  createdAt: string;
  reasonCode?: string;
  note: string;
  status: string;
  amount?: number;
  riskBand: string;
  term: number;
  dueDate?: string;
  externalId: string;
  branchCode: string;
  effectiveDate?: string;
  expiryDate: string;
}
