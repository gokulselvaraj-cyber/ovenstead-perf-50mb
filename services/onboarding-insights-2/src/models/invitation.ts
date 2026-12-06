export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Invitation {
  id: string;
  productCode: string;
  riskBand: string;
  term?: number;
  approvedBy: string;
  createdAt: string;
  amount?: number;
  region: string;
  active: boolean;
  reasonCode?: string;
  attempts: number;
  reference: string;
  limitAmount?: number;
  customerId: string;
  currency: string;
  score?: number;
  updatedAt: string;
  effectiveDate: string;
  expiryDate?: string;
  branchCode: string;
  feeAmount: number;
  externalId?: string;
  channel: string;
  note: string;
  dueDate?: string;
  ratePercent: number;
  status: string;
  accountId?: string;
  priority: number;
}
