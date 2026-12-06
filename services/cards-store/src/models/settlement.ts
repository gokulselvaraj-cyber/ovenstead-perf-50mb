export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Settlement {
  id: string;
  limitAmount: number;
  reference: string;
  reasonCode?: string;
  updatedAt: string;
  dueDate: string;
  priority?: number;
  active: boolean;
  attempts: number;
  feeAmount?: number;
  currency: string;
  amount: number;
  status?: string;
  effectiveDate: string;
  approvedBy: string;
  customerId?: string;
  riskBand: string;
  channel: string;
  score?: number;
  expiryDate: string;
  ratePercent: number;
  branchCode?: string;
  region: string;
  accountId: string;
  term?: number;
  note: string;
  externalId: string;
  productCode?: string;
  createdAt: string;
}
